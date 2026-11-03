package mrl_sch.WebAppCinebook.controller;

import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.CatalogService;
import mrl_sch.WebAppCinebook.service.impl.UserServiceImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebAppController {

    private final UserServiceImpl userService;
    private final CatalogService catalogService;
    public static final String USER_LOGIN = "email";

    public WebAppController(UserServiceImpl userService, CatalogService catalogService) {
        this.userService = userService;
        this.catalogService = catalogService;
    }

    // <editor-fold desc="Login Systeme">
    @GetMapping("/login")
    public String getLoginPage() {
        return "WEB/user/connexion";
    }

    @PostMapping("/signup")
    public String createUser(@ModelAttribute User user){
        try {
            userService.register(user);
        } catch (IllegalArgumentException e) {
            return "redirect:/login?signupError";
        }
        return "redirect:/login";
    }

    // </editor-fold>

    // <editor-fold desc="User">

    @GetMapping({"/", "/accueil"})
    public String accueil(Model model){
        model.addAttribute("movies",catalogService.getAllMovies());
        return "WEB/user/accueil";
    }

    // <editor-fold desc="Films">

    @GetMapping("/film")
    public String films(Model model) {
        model.addAttribute("movies", catalogService.getAllMovies());
        return "WEB/user/film";
    }

    @GetMapping("/film/{id}")
    public String filmDetails(@PathVariable ("id") Long id,Model model){
        model.addAttribute("movie", catalogService.getMovieById(id));
        model.addAttribute("progs", catalogService.getProgsByMovie(id));
        return "WEB/user/film-detail";
    }

    // </editor-fold>

    @GetMapping("/cinemas")
    public String cinemas() { return "WEB/user/cinemas"; }

    @GetMapping("/reserver")
    public String reserver() { return "WEB/user/reserver"; }

    @GetMapping("/reservations")
    public String reservations() { return "WEB/user/reservations"; }

    @GetMapping("/compte")
    public String compte() { return "WEB/user/compte"; }

    // </editor-fold>

    // <editor-fold desc="Admin">

    @GetMapping("/admin/{page}")
    public String admin(@PathVariable("page") String page) {
        return "WEB/admin/" + page;
    }

    // </editor-fold>

}




// <editor-fold desc="Test">

//    @GetMapping("/admin")
//    @PreAuthorize("hasRole('SUPER_ADMIN')")
//    public String adminPage() {
//        return "admin";
//    }

//    @GetMapping("/")
//    public String getindexPage(Model model, @AuthenticationPrincipal UserDetails userDetails){
//        String username = userDetails.getUsername();
//        model.addAttribute(USER_LOGIN, username);
//        model.addAttribute("username", username);
//        return "index";
//    }

// </editor-fold>