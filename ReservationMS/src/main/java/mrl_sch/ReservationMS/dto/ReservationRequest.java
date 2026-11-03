package mrl_sch.ReservationMS.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ReservationRequest(Long userId, Long progId, List<Long> seatIds) {
}
