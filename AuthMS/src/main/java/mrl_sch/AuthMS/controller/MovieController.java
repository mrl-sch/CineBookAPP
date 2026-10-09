package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Movie;
import mrl_sch.AuthMS.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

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

    @GetMapping("/movie/{id}")
    public Movie getMovieById (@PathVariable Long id){
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film Introuvable"));
    }

    @PostMapping("/movie")
    public Movie addMovie(@RequestBody Movie movie){
        return movieRepository.save(movie);
    }

    // A mettre dans service
    @PutMapping("/movie/{id}")
    public Movie putMovieId (@PathVariable Long id, @RequestBody Movie movieDetails){
        return movieRepository.findById(id)
                .map(existingMovie ->{
                    existingMovie.setTitle(movieDetails.getTitle());
                    existingMovie.setDescription(movieDetails.getDescription());
                    existingMovie.setDuration(movieDetails.getDuration());
                    existingMovie.setReleaseDate(movieDetails.getReleaseDate());
                    existingMovie.setPosterUrl(movieDetails.getPosterUrl());

                    return movieRepository.save(existingMovie);
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Movie not found with id " + id));
    }

    @DeleteMapping("/movie/{id}")
    public void deleteMovie(@PathVariable Long id){
        movieRepository.deleteById(id);
    }
}
