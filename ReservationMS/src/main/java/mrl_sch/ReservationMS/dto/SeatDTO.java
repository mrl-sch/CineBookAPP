package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SeatDTO(Long id, String rowLetter,Integer seatNumber) {
}
