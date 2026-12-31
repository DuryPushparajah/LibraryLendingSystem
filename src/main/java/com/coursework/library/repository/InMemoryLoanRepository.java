package com.coursework.library.repository;

import com.coursework.library.model.Loan;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryLoanRepository implements LoanRepository {

    private final Map<Long, Loan> loans = new HashMap<>();

    // Save a loan
    @Override
    public Loan save(Loan loan) {
        loans.put(loan.getLoanId(), loan);
        return loan;
    }

    // Retrieve all loans
    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    // Find a loan by its ID
    @Override
    public Optional<Loan> findById(Long loanId) {
        return Optional.ofNullable(loans.get(loanId));
    }

    // Find all loans belonging to a member
    @Override
    public List<Loan> findByMemberId(Long memberId) {
        List<Loan> memberLoans = new ArrayList<>();

        for (Loan loan : loans.values()) {
            if (loan.getMember().getId().equals(memberId)) {
                memberLoans.add(loan);
            }
        }

        return memberLoans;
    }

    // Count active loans belonging to a member
    @Override
    public long countActiveLoansByMemberId(Long memberId) {
        long count = 0;

        for (Loan loan : loans.values()) {
            if (loan.getMember().getId().equals(memberId)
                    && !loan.isReturned()) {
                count++;
            }
        }

        return count;
    }

    // Check whether an item already has an active loan
    @Override
    public boolean existsActiveLoanByItemId(String itemId) {
        for (Loan loan : loans.values()) {
            if (loan.getLibraryItem().getItemId().equals(itemId)
                    && !loan.isReturned()) {
                return true;
            }
        }

        return false;
    }
}