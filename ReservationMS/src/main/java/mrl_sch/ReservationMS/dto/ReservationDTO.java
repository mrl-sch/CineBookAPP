package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ReservationDTO(Long id, LocalDateTime date, UserDTO user, ProgDTO prog, List<ReservedSeatDTO> reservedSeats) {
}
