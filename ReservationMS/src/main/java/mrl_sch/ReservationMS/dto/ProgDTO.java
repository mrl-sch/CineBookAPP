package mrl_sch.ReservationMS.dto;

import java.time.LocalDateTime;

public record ProgDTO(Long id, LocalDateTime startTime,MovieDTO movie,RoomDTO room) {
}
