package mrl_sch.CatalogMS.service;

import mrl_sch.CatalogMS.dto.CinemaDTO;
import mrl_sch.CatalogMS.service.client.AuthFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {

    private final AuthFeignClient authFeignClient;

    public CinemaService(AuthFeignClient authFeignClient) {
        this.authFeignClient = authFeignClient;
    }

    public List<CinemaDTO> getAllCinemas(){
        List<CinemaDTO> cinemaAll = authFeignClient.getAllCinema();
        return cinemaAll;
    }

    public CinemaDTO getCinemaById(Long id){
        return authFeignClient.getCinemaById(id);
    }

    public CinemaDTO createCinema(CinemaDTO cinema){
        return authFeignClient.createCinema(cinema);
    }
}
