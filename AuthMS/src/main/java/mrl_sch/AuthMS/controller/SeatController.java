package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Seat;
import mrl_sch.AuthMS.repository.SeatRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SeatController {

    private final SeatRepository seatRepository;

    public SeatController(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    @GetMapping("/seat")
    public List<Seat> getSeatsByRoom(@RequestParam("roomId") Long roomId) {
        return seatRepository.findByRoomIdOrderByRowLetterAscSeatNumberAsc(roomId);
    }
}