package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.dto.ReservationRequest;
import mrl_sch.AuthMS.model.Prog;
import mrl_sch.AuthMS.model.Reservation;
import mrl_sch.AuthMS.model.ReservedSeat;
import mrl_sch.AuthMS.model.Seat;
import mrl_sch.AuthMS.model.User;
import mrl_sch.AuthMS.repository.ProgRepository;
import mrl_sch.AuthMS.repository.ReservationRepository;
import mrl_sch.AuthMS.repository.ReservedSeatRepository;
import mrl_sch.AuthMS.repository.SeatRepository;
import mrl_sch.AuthMS.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ReservationController {

    private final ReservationRepository reservationRepository;
    private final ReservedSeatRepository reservedSeatRepository;
    private final UserRepository userRepository;
    private final ProgRepository progRepository;
    private final SeatRepository seatRepository;

    public ReservationController(ReservationRepository reservationRepository, ReservedSeatRepository reservedSeatRepository, UserRepository userRepository, ProgRepository progRepository, SeatRepository seatRepository) {
        this.reservationRepository = reservationRepository;
        this.reservedSeatRepository = reservedSeatRepository;
        this.userRepository = userRepository;
        this.progRepository = progRepository;
        this.seatRepository = seatRepository;
    }

    @PostMapping("/reservation")
    public Reservation createReservation(@RequestBody ReservationRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
        Prog prog = progRepository.findById(request.progId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Séance introuvable"));
        List<Seat> seats = seatRepository.findAllById(request.seatIds());
        if (seats.size() != request.seatIds().size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Siège introuvable");
        }

        Reservation reservation = new Reservation();
        reservation.setDate(LocalDateTime.now());
        reservation.setUser(user);
        reservation.setProg(prog);
        for (Seat seat : seats) {
            reservation.getReservedSeats().add(new ReservedSeat(null, reservation, seat, prog));
        }

        try {
            return reservationRepository.saveAndFlush(reservation);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un des sièges est déjà réservé pour cette séance");
        }
    }

    @GetMapping("/reservation")
    public List<Reservation> getReservations(@RequestParam(value = "userId", required = false) Long userId) {
        if (userId != null) {
            return reservationRepository.findByUserIdOrderByDateDesc(userId);
        }
        return reservationRepository.findAll();
    }

    @GetMapping("/reservation/booked-seats")
    public List<Long> getBookedSeatIds(@RequestParam("progId") Long progId) {
        return reservedSeatRepository.findBookedSeatIdsByProgId(progId);
    }

    @GetMapping("/reservation/{id}")
    public Reservation getReservationById(@PathVariable("id") Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Réservation introuvable"));
    }

    @DeleteMapping("/reservation/{id}")
    public void deleteReservation(@PathVariable("id") Long id) {
        reservationRepository.deleteById(id);
    }
}