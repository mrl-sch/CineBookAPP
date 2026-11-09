package mrl_sch.WebAppCinebook.service.client;

import mrl_sch.WebAppCinebook.dto.MovieDTO;
import mrl_sch.WebAppCinebook.dto.ProgDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "CatalogMS")
public interface CatalogFeignClient {

    @GetMapping("/api/movies")
    List<MovieDTO> getAllMovies();

    @GetMapping("/api/movies/{id}")
    MovieDTO getMovieById(@PathVariable("id") Long id);

    @GetMapping("/api/progs")
    List<ProgDTO> getProgsByMovie(@RequestParam("movieId") Long movieId);

    @GetMapping("/api/progs")
    List<ProgDTO> getUpcomingProgs();
}
