package mrl_sch.ReservationMS.controller;

import mrl_sch.ReservationMS.dto.BookingRequest;
import mrl_sch.ReservationMS.dto.ProgAvailabilityDTO;
import mrl_sch.ReservationMS.dto.ReservationDTO;
import mrl_sch.ReservationMS.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/progs/{progId}/availability")
    public ProgAvailabilityDTO getAvailability(@PathVariable("progId") Long progId){
        return  reservationService.getAvailabilty(progId);
    }

    @PostMapping("/reservations")
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO reserve(@RequestBody BookingRequest request) {
        return reservationService.reserve(request);
    }

    @GetMapping("/reservations")
    public List<ReservationDTO> getUserReservations(@RequestParam("userId") Long userId) {
        return reservationService.getUserReservations(userId);
    }

    @DeleteMapping("/reservations/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable("id") Long id, @RequestParam("userId") Long userId ){
        reservationService.cancel(id, userId);
    }
}
