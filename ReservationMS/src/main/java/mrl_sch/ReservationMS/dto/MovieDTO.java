package mrl_sch.ReservationMS.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MovieDTO(Long id, String title, String posterUrl) {
}
