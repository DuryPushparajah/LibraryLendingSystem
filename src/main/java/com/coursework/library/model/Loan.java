package com.coursework.library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    // Attributes
    private Long loanId;
    private Member member;
    private LibraryItem libraryItem;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;

    // Constructor
    public Loan(Long loanId, Member member,
                LibraryItem libraryItem,
                LocalDate borrowDate,
                LocalDate dueDate) {

        this.loanId = loanId;
        this.member = member;
        this.libraryItem = libraryItem;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.returned = false;
    }

    // Getters and Setters

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    // Check whether the loan is overdue
    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }

    // Calculate overdue days
    public long calculateOverdueDays() {

        if (!isOverdue()) {
            return 0;
        }

        return ChronoUnit.DAYS.between(
                dueDate, LocalDate.now()
        );
    }

    // Mark the item as returned
    public void markAsReturned() {

        if (!returned) {
            this.returned = true;
            this.returnDate = LocalDate.now();
        }
    }

    // Display loan information
    @Override
    public String toString() {

        return "Loan{" +
                "loanId=" + loanId +
                ", member=" + member +
                ", libraryItem=" + libraryItem +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", returned=" + returned +
                '}';
    }
}
