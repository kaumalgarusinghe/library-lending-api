package com.iit.library.repository;

import com.iit.library.model.Loan;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class InMemoryLoanRepository extends InMemoryStore<Loan> implements LoanRepository {

    public InMemoryLoanRepository() {
        LocalDate today = LocalDate.now();
        // id, memberId, itemId, borrowDate, dueDate, returnDate, fine
        save(new Loan(null, 1L, 1L, today.minusDays(5), today.plusDays(16), null, 0.0));
        save(new Loan(null, 2L, 3L, today.minusDays(20), today.minusDays(13), null, 0.0));
        save(new Loan(null, 3L, 2L, today.minusDays(40), today.minusDays(19), today.minusDays(15), 2.0));
        save(new Loan(null, 4L, 4L, today.minusDays(10), today.minusDays(3), today.minusDays(4), 0.0));
        save(new Loan(null, 1L, 5L, today.minusDays(1), today.plusDays(2), null, 0.0));
    }

    @Override
    protected Long getId(Loan loan) {
        return loan.getId();
    }

    @Override
    protected void setId(Loan loan, Long id) {
        loan.setId(id);
    }

    @Override
    public List<Loan> findByMemberId(Long memberId) {
        return findAll().stream()
                .filter(loan -> loan.getMemberId().equals(memberId))
                .toList();
    }

    @Override
    public List<Loan> findByItemId(Long itemId) {
        return findAll().stream()
                .filter(loan -> loan.getItemId().equals(itemId))
                .toList();
    }
}