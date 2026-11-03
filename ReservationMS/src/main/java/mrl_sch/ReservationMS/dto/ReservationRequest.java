package mrl_sch.ReservationMS.dto;

import java.util.List;

public record ReservationRequest(Long userId, Long progId, List<Long> seatIds) {
}
