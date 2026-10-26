package mrl_sch.CatalogMS.controller;

import mrl_sch.CatalogMS.dto.MovieDTO;
import mrl_sch.CatalogMS.service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies/")
public class CgMovieController {

    private final MovieService movieService;

    public CgMovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<MovieDTO> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public MovieDTO getMovieById(@PathVariable("id") Long id) {
        return movieService.getMovieById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovieDTO createMovie(@RequestBody MovieDTO movie) {
        return movieService.createMovie(movie);
    }

    @PutMapping("/{id}")
    public MovieDTO modifyMovie(@PathVariable("id") Long id, @RequestBody MovieDTO movie) {
        return movieService.updateMovie(id, movie);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable("id") Long id) {
        movieService.deleteMovie(id);
    }

}
