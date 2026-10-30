package mrl_sch.WebAppCinebook.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgDTO {
    private Long id;
    private LocalDateTime startTime;
    private MovieDTO movie;
    private RoomDTO room;
}
