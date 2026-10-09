package mrl_sch.CatalogMS.dto;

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
    Long id;
    LocalDateTime startTime;
    MovieDTO movie;
    RoomDTO room;
}
