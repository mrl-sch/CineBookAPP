package mrl_sch.WebAppCinebook.service.client;

import mrl_sch.WebAppCinebook.dto.BookingRequest;
import mrl_sch.WebAppCinebook.dto.ProgAvailabilityDTO;
import mrl_sch.WebAppCinebook.dto.ReservationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ReservationMS")
public interface ReservationFeignClient {

    @GetMapping("/api/progs/{progId}/availability")
    ProgAvailabilityDTO getAvailability(@PathVariable("progId") Long progId);

    @PostMapping("/api/reservations")
    ReservationDTO reserve(@RequestBody BookingRequest request);

    @GetMapping("/api/reservations")
    List<ReservationDTO> getUserReservations(@RequestParam("userId") Long userId);

    @DeleteMapping("/api/reservations/{id}")
    void cancel(@PathVariable("id") Long id, @RequestParam("userId") Long userId);
}