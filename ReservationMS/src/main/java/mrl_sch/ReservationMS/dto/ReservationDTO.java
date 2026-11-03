package mrl_sch.ReservationMS.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ReservationDTO(Long id, LocalDateTime date, UserDTO user, ProgDTO prog, List<ReservedSeatDTO> reservedSeat) {
}
