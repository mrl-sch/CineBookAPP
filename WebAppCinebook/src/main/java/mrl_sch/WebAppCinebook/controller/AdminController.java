package mrl_sch.WebAppCinebook.controller;

import mrl_sch.WebAppCinebook.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CatalogService catalogService;

    public AdminController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public String home() {
        return "redirect:/admin/films";
    }

    @GetMapping("/{page}")
    public String admin(@PathVariable("page") String page) {
        return "WEB/admin/" + page;
    }

    @GetMapping("/films")
    public String films(Model model){
        model.addAttribute("allFilms", catalogService.getAllMovies());
        return "WEB/admin/films";
    }
}
