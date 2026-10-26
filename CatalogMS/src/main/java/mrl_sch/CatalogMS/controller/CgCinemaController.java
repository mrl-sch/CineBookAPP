package mrl_sch.CatalogMS.controller;

import mrl_sch.CatalogMS.dto.CinemaDTO;
import mrl_sch.CatalogMS.service.CinemaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cinemas")
public class CgCinemaController {

    private final CinemaService cinemaService;

    public CgCinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping
    public List<CinemaDTO> getAllCinemas() {
        return cinemaService.getAllCinemas();
    }

    @GetMapping("/{id}")
    public CinemaDTO getCinemaById(@PathVariable("id") Long id) {
        return cinemaService.getCinemaById(id);
    }
}
