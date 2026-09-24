package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Movie;
import mrl_sch.AuthMS.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @PostMapping("/movie")
    public Movie addMovie(@RequestBody Movie movie){
        return movieRepository.save(movie);
    }

    @GetMapping("/movie")
    public List<Movie> getAllMovie(){
        return movieRepository.findAll();
    }

    @GetMapping("/movie/{id}")
    public Movie getMovieById (@PathVariable Long id){
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film Introuvable"));
    }

    @DeleteMapping("/movie/{id}")
    public void deleteMovie(@PathVariable Long id){
        movieRepository.deleteById(id);
    }
}
