package com.iit.library.repository;

import com.iit.library.model.Loan;

import java.util.List;

public interface LoanRepository extends CrudStore<Loan, Long> {

    List<Loan> findByMemberId(Long memberId);

    List<Loan> findByItemId(Long itemId);
}