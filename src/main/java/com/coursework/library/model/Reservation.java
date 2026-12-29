package com.coursework.library.model;

import java.time.LocalDate;

public class Reservation {

    // Attributes
    private Long reservationId;
    private Member member;
    private LibraryItem libraryItem;
    private LocalDate reservationDate;
    private String status;

    // Constructor
    public Reservation(Long reservationId,
                       Member member,
                       LibraryItem libraryItem,
                       LocalDate reservationDate,
                       String status) {

        this.reservationId = reservationId;
        this.member = member;
        this.libraryItem = libraryItem;
        this.reservationDate = reservationDate;
        this.status = status;
    }

    // Getters and Setters

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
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

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Cancel reservation
    public void cancelReservation() {
        this.status = "CANCELLED";
    }

    // Check whether reservation is active
    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(status);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", member=" + member +
                ", libraryItem=" + libraryItem +
                ", reservationDate=" + reservationDate +
                ", status='" + status + '\'' +
                '}';
    }
}

