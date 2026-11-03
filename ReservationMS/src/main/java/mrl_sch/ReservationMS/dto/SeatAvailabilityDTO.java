package mrl_sch.ReservationMS.dto;

public record SeatAvailabilityDTO(Long id, String rowLetter, Integer seatNumber, boolean available) {
}
