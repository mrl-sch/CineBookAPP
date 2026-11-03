package mrl_sch.ReservationMS.client;

import mrl_sch.ReservationMS.dto.ProgDTO;
import mrl_sch.ReservationMS.dto.ReservationDTO;
import mrl_sch.ReservationMS.dto.ReservationRequest;
import mrl_sch.ReservationMS.dto.SeatDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "AuthMS")
public interface AuthClient {

    // Prog and Seat
    @GetMapping("/prog/{id}")
    ProgDTO getProgById(@PathVariable("id") Long id);

    @GetMapping("/seat")
    List<SeatDTO> getSeatsByRoom(@RequestParam("roomId") Long roomId);

    @GetMapping("/reservation/booked-seats")
    List<Long> getBookedSeatIds(@RequestParam("progId") Long progId);

    //Reservation

    @PostMapping("/reservation")
    ReservationDTO createReservation(@RequestBody ReservationRequest request);

    @GetMapping("/reservation")
    List<ReservationDTO> getReservationsByUser(@RequestParam("userId") Long userId);

    @GetMapping("/reservation/{id}")
    ReservationDTO getReservationById(@PathVariable("id") Long id);

    @DeleteMapping("/reservation/{id}")
    void deleteReservation(@PathVariable("id") Long id);

}
