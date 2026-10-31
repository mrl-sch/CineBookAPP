package mrl_sch.CatalogMS.service.client;

import feign.Response;
import mrl_sch.CatalogMS.dto.CinemaDTO;
import mrl_sch.CatalogMS.dto.MovieDTO;
import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.dto.RoomDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "AuthMS")
public interface AuthFeignClient {
    //FILM

    @GetMapping(value = "/movie")
    List<MovieDTO> getAllMovies();

    @GetMapping(value = "/movie/{id}")
    MovieDTO getMovieById(@PathVariable("id") Long id);

    @PostMapping(value = "/movie")
    MovieDTO createMovie(@RequestBody MovieDTO movieDTO);

    @PutMapping(value = "/movie/{id}", consumes = "application/json")
    MovieDTO putMovieId(@PathVariable("id") Long id, @RequestBody MovieDTO movieDTO);

    @DeleteMapping(value = "/movie/{id}")
    void deleteMovie(@PathVariable("id") Long id);



    //CINEMA

    @GetMapping(value = "/cinema")
    List<CinemaDTO> getAllCinema();

    @PostMapping(value = "/cinema")
    CinemaDTO createCinema(@RequestBody CinemaDTO cinemaDTO);

    @GetMapping(value = "/cinema/{id}")
    CinemaDTO getCinemaById(@PathVariable("id") Long id);

    @PutMapping(value = "/cinema/{id}", consumes = "application/json")
    CinemaDTO putCinemaId(@PathVariable("id") Long id, @RequestBody CinemaDTO cinemaDTO);

    @DeleteMapping(value = "/cinema/{id}")
    void deleteCinema(@PathVariable("id") Long id);

    //SALLES

    @GetMapping("/room")
    List<RoomDTO> getAllRooms();

    @GetMapping("/room/{id}")
    RoomDTO getRoomById(@PathVariable("id") Long id);

    @PostMapping("/room")
    RoomDTO createRoom(@RequestBody RoomDTO room);

    @DeleteMapping("/room/{id}")
    void deleteRoom(@PathVariable("id") Long id);

    //SEANCES Et PROG

    @GetMapping("/prog")
    List<ProgDTO> getAllProgs();

    @GetMapping("/prog")
    List<ProgDTO> getProgsByMovie(@RequestParam("movieId") Long movieId);

    @GetMapping("/prog/{id}")
    ProgDTO getProgById(@PathVariable("id") Long id);

    @PostMapping("/prog")
    ProgDTO createProg(@RequestBody ProgDTO prog);

    @DeleteMapping("/prog/{id}")
    void deleteProg(@PathVariable("id") Long id);
}
