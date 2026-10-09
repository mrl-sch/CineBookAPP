package mrl_sch.CatalogMS.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieDTO {
    Long id;
    String title;
    String description;
    Integer duration;
    LocalDate releaseDate;
    String posterUrl;
    LocalDateTime createdAt;
    List<CategoryDTO> categories;
}
