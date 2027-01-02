
package com.coursework.library.service;

import com.coursework.library.model.Loan;
import com.coursework.library.model.Member;
import com.coursework.library.model.LibraryItem;
import com.coursework.library.repository.LoanRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    // Constructor injection
    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // Retrieve all loans
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // Retrieve loans belonging to a member
    public List<Loan> getLoansByMemberId(Long memberId) {
        return loanRepository.findByMemberId(memberId);
    }

    // Borrow a library item
    public Loan borrowItem(Member member, LibraryItem libraryItem) {

        // Rule 1: Check whether the item is already borrowed
        if (loanRepository.existsActiveLoanByItemId(
                libraryItem.getItemId())) {

            throw new IllegalStateException(
                    "This library item is already on loan.");
        }

        // Rule 2: Check for overdue loans
        List<Loan> memberLoans =
                loanRepository.findByMemberId(member.getId());

        for (Loan existingLoan : memberLoans) {

            if (existingLoan.isOverdue()) {
                throw new IllegalStateException(
                        "Member has an overdue loan and cannot borrow.");
            }
        }

        // Rule 3: Enforce membership tier loan limit
        long activeLoanCount =
                loanRepository.countActiveLoansByMemberId(member.getId());

        int maximumLoans =
                member.getMembershipTier().getMaximumActiveLoans();

        if (activeLoanCount >= maximumLoans) {
            throw new IllegalStateException(
                    "Member has reached the maximum active loan limit.");
        }

        // Create the loan
        LocalDate borrowDate = LocalDate.now();

        LocalDate dueDate = borrowDate.plusDays(
                getLoanPeriod(libraryItem));

        Long newLoanId = loanRepository.findAll()
                .stream()
                .mapToLong(Loan::getLoanId)
                .max()
                .orElse(0L) + 1;

        Loan loan = new Loan(
                newLoanId,
                member,
                libraryItem,
                borrowDate,
                dueDate
        );

        // Mark the library item as unavailable
        libraryItem.setAvailable(false);

        // Save the loan
        return loanRepository.save(loan);
    }

    // Determine loan period based on item type
    private int getLoanPeriod(LibraryItem libraryItem) {

        switch (libraryItem.getItemType()) {

            case "Book":
                return 14;

            case "DVD":
                return 7;

            case "Journal":
                return 5;

            default:
                throw new IllegalArgumentException(
                        "Unknown library item type.");
        }
    }

    // Return a borrowed item
    public Loan returnItem(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Loan not found with ID: " + loanId));

        if (loan.isReturned()) {
            throw new IllegalStateException(
                    "This loan has already been returned.");
        }

        // Mark the loan as returned
        loan.markAsReturned();

        // Mark the library item as available again
        loan.getLibraryItem().setAvailable(true);

        return loanRepository.save(loan);
    }

    // Check whether a member has overdue loans
    public boolean hasOverdueLoans(Long memberId) {

        List<Loan> memberLoans =
                loanRepository.findByMemberId(memberId);

        for (Loan loan : memberLoans) {

            if (loan.isOverdue()) {
                return true;
            }
        }

        return false;
    }
}
