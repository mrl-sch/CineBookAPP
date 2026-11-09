package mrl_sch.WebAppCinebook.service;

import mrl_sch.WebAppCinebook.dto.MovieDTO;
import mrl_sch.WebAppCinebook.dto.ProgDTO;
import mrl_sch.WebAppCinebook.service.client.CatalogFeignClient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CatalogService {

    private final CatalogFeignClient catalogFeignClient;

    public CatalogService(CatalogFeignClient catalogFeignClient) {
        this.catalogFeignClient = catalogFeignClient;
    }

    public List<MovieDTO> getAllMovies(){
        return catalogFeignClient.getAllMovies();
    }

    public MovieDTO getMovieById(Long id){
        return catalogFeignClient.getMovieById(id);
    }

    public List<ProgDTO> getProgsByMovie(Long movieId){
        return catalogFeignClient.getProgsByMovie(movieId);
    }

    // All movie list for film
    public Map<Long, List<ProgDTO>> getProgsByMovieId() {
        Map<Long, List<ProgDTO>> progsByMovie = new HashMap<>();

        for (ProgDTO prog : catalogFeignClient.getUpcomingProgs()) {
            Long movieId = prog.getMovie().getId();

            if (!progsByMovie.containsKey(movieId)) {
                progsByMovie.put(movieId, new ArrayList<>());   // première séance de ce film
            }
            progsByMovie.get(movieId).add(prog);
        }
        return progsByMovie;
    }
}
