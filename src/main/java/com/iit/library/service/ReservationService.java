package com.iit.library.service;

import com.iit.library.exception.NotFoundException;
import com.iit.library.model.Reservation;
import com.iit.library.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final MemberService memberService;
    private final LibraryItemService itemService;
    private final Clock clock;

    public ReservationService(ReservationRepository reservationRepository,
                              MemberService memberService,
                              LibraryItemService itemService,
                              Clock clock) {
        this.reservationRepository = reservationRepository;
        this.memberService = memberService;
        this.itemService = itemService;
        this.clock = clock;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation " + id + " not found"));
    }

    public Reservation createReservation(Reservation reservation) {
        memberService.getMember(reservation.getMemberId());
        itemService.getItem(reservation.getItemId());
        reservation.setId(null);
        reservation.setReservedDate(LocalDate.now(clock));
        return reservationRepository.save(reservation);
    }

    public Reservation updateReservation(Long id, Reservation updated) {
        Reservation existing = getReservation(id);
        memberService.getMember(updated.getMemberId());
        itemService.getItem(updated.getItemId());
        updated.setId(id);
        updated.setReservedDate(existing.getReservedDate());
        return reservationRepository.save(updated);
    }

    public void deleteReservation(Long id) {
        getReservation(id);
        reservationRepository.deleteById(id);
    }
}