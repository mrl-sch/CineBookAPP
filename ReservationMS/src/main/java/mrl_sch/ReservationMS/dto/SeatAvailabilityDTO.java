package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SeatAvailabilityDTO(Long id, String rowLetter, Integer seatNumber, boolean available) {
}
