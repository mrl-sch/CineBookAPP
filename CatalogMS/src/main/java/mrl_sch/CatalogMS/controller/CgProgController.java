package mrl_sch.CatalogMS.controller;

import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.service.ProgService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progs")
public class CgProgController {

    private final ProgService progService;

    public CgProgController(ProgService progService) {
        this.progService = progService;
    }

    @GetMapping
    public List<ProgDTO> getUpcomingProgs(@RequestParam(value = "movieId", required = false) Long movieId) {
        if (movieId != null) {
            return progService.getUpcomingProgsByMovie(movieId);
        }
        return progService.getUpcomingProgs();
    }


    @GetMapping("/{id}")
    public ProgDTO getProgById(@PathVariable("id") Long id) {
        return progService.getProgById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProgDTO createProg(@RequestBody ProgDTO prog) {
        return progService.createProg(prog);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProg(@PathVariable("id") Long id) {
        progService.deleteProg(id);
    }
}
