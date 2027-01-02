
package com.coursework.library.repository;

import com.coursework.library.model.Reservation;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryReservationRepository
        implements ReservationRepository {

    private final Map<Long, Reservation> reservations =
            new HashMap<>();

    @Override
    public Reservation save(Reservation reservation) {
        reservations.put(
                reservation.getReservationId(), reservation
        );
        return reservation;
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(reservations.values());
    }

    @Override
    public Optional<Reservation> findById(Long reservationId) {
        return Optional.ofNullable(reservations.get(reservationId));
    }

    @Override
    public List<Reservation> findByMemberId(Long memberId) {
        List<Reservation> memberReservations = new ArrayList<>();

        for (Reservation reservation : reservations.values()) {
            if (reservation.getMember().getId().equals(memberId)) {
                memberReservations.add(reservation);
            }
        }

        return memberReservations;
    }
}

