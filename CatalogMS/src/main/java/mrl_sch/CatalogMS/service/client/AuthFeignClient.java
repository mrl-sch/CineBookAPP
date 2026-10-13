package mrl_sch.CatalogMS.service.client;

import feign.Response;
import mrl_sch.CatalogMS.dto.CinemaDTO;
import mrl_sch.CatalogMS.dto.MovieDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "AuthMS")
public interface AuthFeignClient {
    //FILM

    @GetMapping(value = "/movie", consumes = "application/json")
    public List<MovieDTO> getAllMovie();

    @GetMapping(value = "/movie/{id}", consumes = "application/json")
    public ResponseEntity<MovieDTO> getMovieById(@PathVariable Long id, @RequestBody MovieDTO movieDTO);

    @PutMapping(value = "/movie/{id}", consumes = "application/json")
    public ResponseEntity<MovieDTO> putMovieId(@PathVariable Long id, @RequestBody MovieDTO movieDTO);

    @DeleteMapping(value = "/movie/{id}",consumes = "application/json")
    public ResponseEntity<MovieDTO> deleteMapping(@PathVariable Long id, @RequestBody MovieDTO movieDTO);



    //CINEMA

    @GetMapping(value = "/cinema", consumes = "application/json")
    public List<CinemaDTO> getAllCinema();

    @GetMapping(value = "/cinema/{id}", consumes = "application/json")
    public ResponseEntity<CinemaDTO> getCinemaById(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO);

    @PutMapping(value = "/cinema/{id}", consumes = "application/json")
    public ResponseEntity<CinemaDTO> putCinemaId(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO);

    @DeleteMapping(value = "/cinema/{id}",consumes = "application/json")
    public ResponseEntity<CinemaDTO> deleteCinema(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO);

    //SALLES

    //SEANCES
}
