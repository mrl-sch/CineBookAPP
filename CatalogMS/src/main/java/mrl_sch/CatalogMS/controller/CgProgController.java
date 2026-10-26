package mrl_sch.CatalogMS.controller;

import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.service.ProgService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/progs")
public class CgProgController {

    private final ProgService progService;

    public CgProgController(ProgService progService) {
        this.progService = progService;
    }

    @GetMapping
    public List<ProgDTO> getUpcomingProgs(){
        return progService.getUpcomingProgs();
    }
}
