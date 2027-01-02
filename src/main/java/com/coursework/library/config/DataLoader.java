
package com.coursework.library.config;

import com.coursework.library.model.Book;
import com.coursework.library.model.DVD;
import com.coursework.library.model.Journal;
import com.coursework.library.model.LibraryItem;
import com.coursework.library.model.Loan;
import com.coursework.library.model.Member;
import com.coursework.library.model.MemberTier;
import com.coursework.library.model.Reservation;

import com.coursework.library.repository.LibraryItemRepository;
import com.coursework.library.repository.MemberRepository;
import com.coursework.library.repository.LoanRepository;
import com.coursework.library.repository.ReservationRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final LibraryItemRepository libraryItemRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final ReservationRepository reservationRepository;

    public DataLoader(
            LibraryItemRepository libraryItemRepository,
            MemberRepository memberRepository,
            LoanRepository loanRepository,
            ReservationRepository reservationRepository) {

        this.libraryItemRepository = libraryItemRepository;
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void run(String... args) {

        // =====================================
        // 1. SAMPLE BOOKS
        // =====================================

        LibraryItem book1 = libraryItemRepository.save(
                new Book("B001", "Clean Code", "Robert C. Martin"));

        LibraryItem book2 = libraryItemRepository.save(
                new Book("B002", "Effective Java", "Joshua Bloch"));

        libraryItemRepository.save(
                new Book("B003", "The Pragmatic Programmer",
                        "Andrew Hunt"));

        libraryItemRepository.save(
                new Book("B004", "Introduction to Algorithms",
                        "Thomas H. Cormen"));

        libraryItemRepository.save(
                new Book("B005", "Head First Java", "Kathy Sierra"));


        // =====================================
        // 2. SAMPLE DVDs
        // =====================================

        LibraryItem dvd1 = libraryItemRepository.save(
                new DVD("D001", "The Social Network",
                        "David Fincher", 120));

        LibraryItem dvd2 = libraryItemRepository.save(
                new DVD("D002", "The Imitation Game",
                        "Morten Tyldum", 114));

        libraryItemRepository.save(
                new DVD("D003", "Interstellar",
                        "Christopher Nolan", 169));

        libraryItemRepository.save(
                new DVD("D004", "Inception",
                        "Christopher Nolan", 148));

        libraryItemRepository.save(
                new DVD("D005", "The Matrix",
                        "The Wachowskis", 136));


        // =====================================
        // 3. SAMPLE JOURNALS
        // =====================================

        LibraryItem journal1 = libraryItemRepository.save(
                new Journal("J001", "Journal of Computer Science",
                        "Various Authors", "Tech Publications", 1));

        LibraryItem journal2 = libraryItemRepository.save(
                new Journal("J002", "International Journal of AI",
                        "Various Authors", "Science Publishers", 2));

        libraryItemRepository.save(
                new Journal("J003", "Software Engineering Review",
                        "Various Authors", "Academic Press", 3));

        libraryItemRepository.save(
                new Journal("J004", "Data Science Research",
                        "Various Authors", "Research Publications", 4));

        libraryItemRepository.save(
                new Journal("J005", "Computing and Technology",
                        "Various Authors", "Technology Press", 5));


        // =====================================
        // 4. SAMPLE MEMBERS
        // =====================================

        Member member1 = memberRepository.save(
                new Member(1L, "Amal Perera",
                        "amal@example.com", MemberTier.BASIC));

        Member member2 = memberRepository.save(
                new Member(2L, "Nethmi Silva",
                        "nethmi@example.com", MemberTier.STANDARD));

        Member member3 = memberRepository.save(
                new Member(3L, "Kavindu Fernando",
                        "kavindu@example.com", MemberTier.PREMIUM));

        Member member4 = memberRepository.save(
                new Member(4L, "Tharushi Jayasinghe",
                        "tharushi@example.com", MemberTier.STANDARD));

        Member member5 = memberRepository.save(
                new Member(5L, "Ravindu Dias",
                        "ravindu@example.com", MemberTier.BASIC));


        // =====================================
        // 5. SAMPLE LOANS
        // =====================================

        LocalDate today = LocalDate.now();

        // Loan 1 - Active Book loan
        book1.setAvailable(false);

        loanRepository.save(
                new Loan(1L, member1, book1,
                        today.minusDays(2),
                        today.plusDays(12)));

        // Loan 2 - Active DVD loan
        dvd1.setAvailable(false);

        loanRepository.save(
                new Loan(2L, member2, dvd1,
                        today.minusDays(1),
                        today.plusDays(6)));

        // Loan 3 - Active Journal loan
        journal1.setAvailable(false);

        loanRepository.save(
                new Loan(3L, member3, journal1,
                        today.minusDays(2),
                        today.plusDays(3)));

        // Loan 4 - Returned Book loan
        Loan returnedLoan = new Loan(
                4L,
                member4,
                book2,
                today.minusDays(20),
                today.minusDays(6)
        );

        returnedLoan.setReturned(true);
        returnedLoan.setReturnDate(today.minusDays(8));

        loanRepository.save(returnedLoan);

        // Loan 5 - Active DVD loan
        dvd2.setAvailable(false);

        loanRepository.save(
                new Loan(5L, member5, dvd2,
                        today.minusDays(2),
                        today.plusDays(5)));


        // =====================================
        // 6. SAMPLE RESERVATIONS
        // =====================================

        reservationRepository.save(
                new Reservation(1L, member1, book1,
                        today.minusDays(1), "ACTIVE"));

        reservationRepository.save(
                new Reservation(2L, member2, dvd1,
                        today.minusDays(2), "ACTIVE"));

        reservationRepository.save(
                new Reservation(3L, member3, journal2,
                        today, "ACTIVE"));

        reservationRepository.save(
                new Reservation(4L, member4, book2,
                        today.minusDays(3), "CANCELLED"));

        reservationRepository.save(
                new Reservation(5L, member5, dvd2,
                        today, "ACTIVE"));


        // =====================================
        // 7. STARTUP SUMMARY
        // =====================================

        System.out.println("====================================");
        System.out.println("LIBRARY SAMPLE DATA LOADED!");
        System.out.println("====================================");
        System.out.println("Library Items : 15");
        System.out.println("Members       : 5");
        System.out.println("Loans         : 5");
        System.out.println("Reservations  : 5");
        System.out.println("====================================");
    }
}
