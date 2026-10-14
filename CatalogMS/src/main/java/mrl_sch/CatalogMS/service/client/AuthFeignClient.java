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
    public List<MovieDTO> getAllMovies();

    @GetMapping(value = "/movie/{id}")
    public ResponseEntity<MovieDTO> getMovieById(@PathVariable Long id);

    @PutMapping(value = "/movie/{id}", consumes = "application/json")
    public ResponseEntity<MovieDTO> putMovieId(@PathVariable Long id, @RequestBody MovieDTO movieDTO);

    @DeleteMapping(value = "/movie/{id}",consumes = "application/json")
    public ResponseEntity<MovieDTO> deleteMapping(@PathVariable Long id);



    //CINEMA

    @GetMapping(value = "/cinema")
    public List<CinemaDTO> getAllCinema();

    @GetMapping(value = "/cinema/{id}", consumes = "application/json")
    public ResponseEntity<CinemaDTO> getCinemaById(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO);

    @PutMapping(value = "/cinema/{id}", consumes = "application/json")
    public ResponseEntity<CinemaDTO> putCinemaId(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO);

    @DeleteMapping(value = "/cinema/{id}",consumes = "application/json")
    public ResponseEntity<CinemaDTO> deleteCinema(@PathVariable Long id);

    //SALLES

    @GetMapping("/room")
    List<RoomDTO> getAllRooms();

    @GetMapping("/room/{id}")
    RoomDTO getRoomById(@PathVariable("id") Long id);

    @PostMapping("/room")
    RoomDTO createRoom(@RequestBody RoomDTO room);

    @DeleteMapping("/room/{id}")
    void deleteRoom(@PathVariable("id") Long id);

    //SEANCES

    @GetMapping("/prog")
    List<ProgDTO> getAllProgs();

    @GetMapping("/prog/{id}")
    ProgDTO getProgById(@PathVariable("id") Long id);

    @PostMapping("/prog")
    ProgDTO createProg(@RequestBody ProgDTO prog);

    @DeleteMapping("/prog/{id}")
    void deleteProg(@PathVariable("id") Long id);
}
