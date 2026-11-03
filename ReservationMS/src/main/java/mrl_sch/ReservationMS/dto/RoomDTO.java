package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RoomDTO(Long id, String name) {
}
