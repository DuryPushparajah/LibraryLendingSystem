package com.coursework.library.repository;

import com.coursework.library.model.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    List<Loan> findAll();

    Optional<Loan> findById(Long loanId);

    Loan save(Loan loan);

    void deleteById(Long loanId);

    List<Loan> findByMemberId(Long memberId);

    long countActiveLoansByMemberId(Long memberId);

    boolean existsActiveLoanByItemId(String itemId);
}
