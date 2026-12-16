package com.iit.library.service;

import com.iit.library.exception.BadRequestException;
import com.iit.library.exception.ConflictException;
import com.iit.library.exception.NotFoundException;
import com.iit.library.model.LibraryItem;
import com.iit.library.model.Loan;
import com.iit.library.repository.LoanRepository;
import com.iit.library.rule.FineRule;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final MemberService memberService;
    private final LibraryItemService itemService;
    private final Clock clock;
    private final FineRule fineRule;

    public LoanService(LoanRepository loanRepository,
                       MemberService memberService,
                       LibraryItemService itemService,
                       Clock clock,
                       FineRule fineRule) {
        this.loanRepository = loanRepository;
        this.memberService = memberService;
        this.itemService = itemService;
        this.clock = clock;
        this.fineRule = fineRule;
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoan(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Loan " + id + " not found"));
    }

    public List<Loan> getLoansByMember(Long memberId) {
        memberService.getMember(memberId);
        return loanRepository.findByMemberId(memberId);
    }

    public Loan borrow(Long memberId, Long itemId) {
        memberService.getMember(memberId);
        LibraryItem item = itemService.getItem(itemId);
        LocalDate today = LocalDate.now(clock);

        // Rule 1: an item that is already on loan cannot be borrowed
        for (Loan existing : loanRepository.findByItemId(itemId)) {
            if (existing.getReturnDate() == null) {
                throw new ConflictException("Item is already on loan");
            }
        }

        // Rule 2: a member with an overdue loan cannot borrow
        for (Loan existing : loanRepository.findByMemberId(memberId)) {
            if (existing.getReturnDate() == null && existing.getDueDate().isBefore(today)) {
                throw new ConflictException("Member has an overdue loan");
            }
        }

        LocalDate dueDate = today.plusDays(item.getLoanPeriodDays());
        Loan loan = new Loan(null, memberId, itemId, today, dueDate, null, 0.0);
        return loanRepository.save(loan);
    }

    public Loan returnItem(Long loanId) {
        Loan loan = getLoan(loanId);

        if (loan.getReturnDate() != null) {
            throw new BadRequestException("Loan already returned");
        }
        LocalDate today = LocalDate.now(clock);
        long daysOverdue = ChronoUnit.DAYS.between(loan.getDueDate(), today);
        if (daysOverdue > 0) {
            LibraryItem item = itemService.getItem(loan.getItemId());
            loan.setFine(fineRule.calculateFine(item, daysOverdue));
        }
        loan.setReturnDate(today);
        return loanRepository.save(loan);
    }



}