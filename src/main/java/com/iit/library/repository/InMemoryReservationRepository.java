package com.iit.library.repository;

import com.iit.library.model.Reservation;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public class InMemoryReservationRepository extends InMemoryStore<Reservation> implements ReservationRepository {

    public InMemoryReservationRepository() {
        LocalDate today = LocalDate.now();
        // id, memberId, itemId, reservedDate
        save(new Reservation(null, 3L, 1L, today.minusDays(2)));
        save(new Reservation(null, 4L, 3L, today.minusDays(1)));
        save(new Reservation(null, 5L, 5L, today));
        save(new Reservation(null, 1L, 4L, today.minusDays(3)));
        save(new Reservation(null, 2L, 2L, today.minusDays(4)));
    }

    @Override
    protected Long getId(Reservation reservation) {
        return reservation.getId();
    }

    @Override
    protected void setId(Reservation reservation, Long id) {
        reservation.setId(id);
    }
}