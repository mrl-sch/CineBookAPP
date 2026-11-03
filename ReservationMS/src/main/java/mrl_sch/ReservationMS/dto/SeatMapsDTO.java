package mrl_sch.ReservationMS.dto;

import java.util.List;

public record SeatMapsDTO(ProgDTO prog, List<SeatAvailabilityDTO> seats) {
}
