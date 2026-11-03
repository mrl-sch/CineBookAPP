package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ProgDTO(Long id, LocalDateTime startTime,MovieDTO movie,RoomDTO room) {
}
