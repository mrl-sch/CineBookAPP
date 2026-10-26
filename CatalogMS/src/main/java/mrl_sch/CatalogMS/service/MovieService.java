package mrl_sch.CatalogMS.service;

import mrl_sch.CatalogMS.dto.MovieDTO;
import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.service.client.AuthFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final AuthFeignClient authFeignClient;

    public MovieService(AuthFeignClient authFeignClient) {
        this.authFeignClient = authFeignClient;
    }

    public List<MovieDTO> getAllMovies(){
        List<MovieDTO> allMovies = authFeignClient.getAllMovies();
        return allMovies;
    }

    public MovieDTO getMovieById(Long id){
       return authFeignClient.getMovieById(id);
    }

    public MovieDTO createMovie(MovieDTO movie){
        return authFeignClient.createMovie(movie);
    }

    public MovieDTO updateMovie(Long id,MovieDTO movie){
        return authFeignClient.putMovieId(id, movie);
    }

    public void deleteMovie(Long id){
        authFeignClient.deleteMovie(id);
    }
}
