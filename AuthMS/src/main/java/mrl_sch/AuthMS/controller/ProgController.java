package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Prog;
import mrl_sch.AuthMS.repository.ProgRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class ProgController {

    private final ProgRepository progRepository;

    public ProgController(ProgRepository progRepository) {
        this.progRepository = progRepository;
    }

    @PostMapping("/prog")
    public Prog createProg(@RequestBody Prog prog){
        return progRepository.save(prog);
    }

    @GetMapping("/prog")
    public List<Prog> getProgs(@RequestParam(value = "movieId", required = false) Long movieId){
        if (movieId != null){
            return progRepository.findByMovieIdOrderByStartTime(movieId);
        }
        return progRepository.findAll();
    }

    @GetMapping("/prog/{id}")
    public Prog findProgById(@PathVariable Long id){
        return progRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Programmation introuvable"));
    }

    @DeleteMapping("/prog/{id}")
    public void deleteProgById(@PathVariable Long id){
        progRepository.deleteById(id);
    }
}
