package mrl_sch.CatalogMS.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomDTO {
    Long id;
    String name;
    Integer capacity;
    CinemaDTO cinema;

}
