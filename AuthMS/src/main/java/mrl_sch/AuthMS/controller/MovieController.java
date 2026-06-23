package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Movie;
import mrl_sch.AuthMS.repository.MovieRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping("/movie")
    public List<Movie> getAllMovie(){
        return movieRepository.findAll();
    }
}
