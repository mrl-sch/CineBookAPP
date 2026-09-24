package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Reservation;
import mrl_sch.AuthMS.repository.ReservationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class ReservationController {

    private final ReservationRepository reservationRepository;

    public ReservationController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @PostMapping("/reservation")
    public Reservation createReservation(@RequestBody Reservation reservation){
        return reservationRepository.save(reservation);
    }

    @GetMapping("/reservation")
    public List<Reservation> getAllReservation(){
        return reservationRepository.findAll();
    }

    @GetMapping("/reservation/{id}")
    public Reservation getReseById(@PathVariable Long id){
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
    }

    @DeleteMapping("/reservation/{id}")
    public void deleteReservation(@PathVariable Long id){
        reservationRepository.deleteById(id);
    }
}
