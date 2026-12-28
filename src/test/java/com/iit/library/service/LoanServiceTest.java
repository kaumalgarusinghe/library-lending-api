package com.iit.library.service;

import com.iit.library.exception.BadRequestException;
import com.iit.library.exception.ConflictException;
import com.iit.library.model.Book;
import com.iit.library.model.Journal;
import com.iit.library.model.LibraryItem;
import com.iit.library.model.Loan;
import com.iit.library.repository.LoanRepository;
import com.iit.library.rule.FineRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import com.iit.library.exception.NotFoundException;

import com.iit.library.model.DVD;
import com.iit.library.model.PopularItem;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;
    @Mock
    private MemberService memberService;
    @Mock
    private LibraryItemService itemService;
    @Mock
    private FineRule fineRule;

    // "today" is fixed at 10 January 2027
    private final Clock clock = Clock.fixed(Instant.parse("2027-01-10T00:00:00Z"), ZoneOffset.UTC);

    private LoanService loanService;

    @BeforeEach
    void setUp() {
        loanService = new LoanService(loanRepository, memberService, itemService, clock, fineRule);
    }

    @Test
    void borrowIsRejectedWhenItemIsAlreadyOnLoan() {
        Loan activeLoan = new Loan(1L, 1L, 1L, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 22), null, 0.0);
        when(loanRepository.findByItemId(1L)).thenReturn(List.of(activeLoan));

        assertThrows(ConflictException.class, () -> loanService.borrow(5L, 1L));
    }

    @Test
    void borrowIsRejectedWhenMemberHasAnOverdueLoan() {
        Loan overdueLoan = new Loan(2L, 2L, 3L, LocalDate.of(2026, 12, 20), LocalDate.of(2027, 1, 1), null, 0.0);
        when(loanRepository.findByMemberId(2L)).thenReturn(List.of(overdueLoan));

        assertThrows(ConflictException.class, () -> loanService.borrow(2L, 4L));
    }

    @Test
    void borrowSetsDueDateFromTheItemsOwnLoanPeriod() {
        when(itemService.getItem(1L)).thenReturn(new Book(1L, "Clean Code", "Robert C. Martin"));
        when(loanRepository.save(any(Loan.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Loan loan = loanService.borrow(5L, 1L);

        // a book is lent for 21 days: 10 January + 21 days = 31 January
        assertEquals(LocalDate.of(2027, 1, 31), loan.getDueDate());
    }

    @Test
    void returnIsRejectedWhenLoanIsAlreadyReturned() {
        Loan returnedLoan = new Loan(1L, 1L, 1L, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 22),
                LocalDate.of(2027, 1, 5), 0.0);
        when(loanRepository.findById(1L)).thenReturn(Optional.of(returnedLoan));

        assertThrows(BadRequestException.class, () -> loanService.returnItem(1L));
    }

    @Test
    void lateReturnGetsTheFineFromTheFineRule() {
        Loan lateLoan = new Loan(1L, 1L, 3L, LocalDate.of(2027, 1, 2), LocalDate.of(2027, 1, 5), null, 0.0);
        LibraryItem journal = new Journal(3L, "IEEE Software", 42);
        when(loanRepository.findById(1L)).thenReturn(Optional.of(lateLoan));
        when(itemService.getItem(3L)).thenReturn(journal);
        when(fineRule.calculateFine(journal, 5L)).thenReturn(1.25);
        when(loanRepository.save(any(Loan.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Loan returned = loanService.returnItem(1L);

        // due on 5 January, returned on 10 January: 5 days late
        assertEquals(1.25, returned.getFine(), 0.001);
        assertEquals(LocalDate.of(2027, 1, 10), returned.getReturnDate());
    }
    @Test
    void borrowIsRejectedWhenMemberDoesNotExist() {
        when(memberService.getMember(99L)).thenThrow(new NotFoundException("Member 99 not found"));

        assertThrows(NotFoundException.class, () -> loanService.borrow(99L, 1L));
    }

    @Test
    void returnIsRejectedWhenLoanDoesNotExist() {
        when(loanRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> loanService.returnItem(99L));
    }

    @Test
    void popularItemsAreSortedByLoanCountAndLimited() {
        Loan a1 = new Loan(1L, 1L, 1L, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 22), LocalDate.of(2027, 1, 5), 0.0);
        Loan a2 = new Loan(2L, 2L, 1L, LocalDate.of(2027, 1, 2), LocalDate.of(2027, 1, 23), LocalDate.of(2027, 1, 6), 0.0);
        Loan a3 = new Loan(3L, 3L, 1L, LocalDate.of(2027, 1, 3), LocalDate.of(2027, 1, 24), LocalDate.of(2027, 1, 7), 0.0);
        Loan b1 = new Loan(4L, 1L, 2L, LocalDate.of(2027, 1, 4), LocalDate.of(2027, 1, 11), LocalDate.of(2027, 1, 8), 0.0);
        when(loanRepository.findAll()).thenReturn(List.of(a1, a2, a3, b1));
        when(itemService.getItem(1L)).thenReturn(new Book(1L, "Clean Code", "Robert C. Martin"));
        when(itemService.getItem(2L)).thenReturn(new DVD(2L, "The Matrix", 136));

        List<PopularItem> result = loanService.getPopularItems(1);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getItemId().longValue());
        assertEquals(3L, result.get(0).getLoanCount());
    }

    @Test
    void popularItemsRejectsALimitBelowOne() {
        assertThrows(BadRequestException.class, () -> loanService.getPopularItems(0));
    }

    @Test
    void popularItemsReturnsFewerResultsWhenLimitIsLargerThanTheData() {
        Loan a1 = new Loan(1L, 1L, 1L, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 22), LocalDate.of(2027, 1, 5), 0.0);
        Loan a2 = new Loan(2L, 2L, 1L, LocalDate.of(2027, 1, 2), LocalDate.of(2027, 1, 23), LocalDate.of(2027, 1, 6), 0.0);
        Loan b1 = new Loan(3L, 3L, 2L, LocalDate.of(2027, 1, 3), LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 8), 0.0);
        when(loanRepository.findAll()).thenReturn(List.of(a1, a2, b1));
        when(itemService.getItem(1L)).thenReturn(new Book(1L, "Clean Code", "Robert C. Martin"));
        when(itemService.getItem(2L)).thenReturn(new DVD(2L, "The Matrix", 136));

        List<PopularItem> result = loanService.getPopularItems(5);

        // only two items were ever borrowed, so only two come back, most borrowed first
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getItemId().longValue());
        assertEquals(2L, result.get(0).getLoanCount());
        assertEquals(2L, result.get(1).getItemId().longValue());
    }
}
