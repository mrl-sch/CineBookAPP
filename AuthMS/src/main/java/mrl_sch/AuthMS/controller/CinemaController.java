package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Cinema;
import mrl_sch.AuthMS.repository.CinemaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class CinemaController {
    private final CinemaRepository cinemaRepository;

    public CinemaController(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    @PostMapping("/cinema")
    public Cinema cinemaCreate(@RequestBody Cinema cinema){
        return cinemaRepository.save(cinema);
    }

    @GetMapping("/cinema")
    public List<Cinema> getAllCinemas(){
        return cinemaRepository.findAll();
    }

    @GetMapping("/cinema/{id}")
    public Cinema getCinemaById (@PathVariable Long id){
        return cinemaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cinéma introuvable"));
    }

    @DeleteMapping("/cinemas/{id}")
    public void deleteCinema(@PathVariable Long id) {
        cinemaRepository.deleteById(id);
    }
}
