package mrl_sch.WebAppCinebook.service;

import mrl_sch.WebAppCinebook.dto.MovieDTO;
import mrl_sch.WebAppCinebook.dto.ProgDTO;
import mrl_sch.WebAppCinebook.service.client.CatalogFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
