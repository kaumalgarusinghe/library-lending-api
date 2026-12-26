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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.iit.library.model.PopularItem;
import java.util.Comparator;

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

    public Map<String, Object> getSummary() {
        List<Loan> loans = loanRepository.findAll();
        LocalDate today = LocalDate.now(clock);

        long activeLoans = loans.stream()
                .filter(loan -> loan.getReturnDate() == null)
                .count();

        long overdueLoans = loans.stream()
                .filter(loan -> loan.getReturnDate() == null && loan.getDueDate().isBefore(today))
                .count();

        double totalFines = loans.stream()
                .mapToDouble(Loan::getFine)
                .sum();

        Map<String, Long> loansPerItemType = loans.stream()
                .collect(Collectors.groupingBy(
                        loan -> itemService.getItem(loan.getItemId()).getType(),
                        Collectors.counting()));

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalLoans", loans.size());
        summary.put("activeLoans", activeLoans);
        summary.put("overdueLoans", overdueLoans);
        summary.put("totalFines", totalFines);
        summary.put("loansPerItemType", loansPerItemType);
        return summary;
    }

    public List<PopularItem> getPopularItems(int limit) {
        if (limit < 1) {
            throw new BadRequestException("Limit must be at least 1");
        }

        // 1. count how many loans each item has
        Map<Long, Long> loanCounts = loanRepository.findAll().stream()
                .collect(Collectors.groupingBy(Loan::getItemId, Collectors.counting()));

        // 2. turn each count into a PopularItem, 3. sort (most loans first, ties by title), keep the top N
        return loanCounts.entrySet().stream()
                .map(entry -> {
                    LibraryItem item = itemService.getItem(entry.getKey());
                    return new PopularItem(item.getId(), item.getTitle(), item.getType(), entry.getValue());
                })
                .sorted(Comparator.comparingLong(PopularItem::getLoanCount).reversed()
                        .thenComparing(PopularItem::getTitle))
                .limit(limit)
                .toList();
    }



}