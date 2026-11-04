package mrl_sch.WebAppCinebook.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReservationDTO {
    private Long id;
    private LocalDateTime date;
    private ProgDTO prog;
    private List<ReservedSeatDTO> reservedSeats;
}