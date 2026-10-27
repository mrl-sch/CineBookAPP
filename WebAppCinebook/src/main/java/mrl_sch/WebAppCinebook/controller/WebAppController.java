package mrl_sch.WebAppCinebook.controller;

import mrl_sch.WebAppCinebook.model.User;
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
    public static final String USER_LOGIN = "email";

    public WebAppController(UserServiceImpl userService) {
        this.userService = userService;
    }

//    @GetMapping("/")
//    public String getindexPage(Model model, @AuthenticationPrincipal UserDetails userDetails){
//        String username = userDetails.getUsername();
//        model.addAttribute(USER_LOGIN, username);
//        model.addAttribute("username", username);
//        return "index";
//    }

    @GetMapping({"/", "/accueil"})
    public String accueil(){
        return "WEB/user/accueil";
    }

    @GetMapping("/film")
    public String films() { return "WEB/user/film"; }

    @GetMapping("/film-detail")
    public String filmDetail() { return "WEB/user/film-detail"; }

    @GetMapping("/cinemas")
    public String cinemas() { return "WEB/user/cinemas"; }

    @GetMapping("/reserver")
    public String reserver() { return "WEB/user/reserver"; }

    @GetMapping("/reservations")
    public String reservations() { return "WEB/user/reservations"; }

    @GetMapping("/compte")
    public String compte() { return "WEB/user/compte"; }

    @GetMapping("/admin/{page}")
    public String admin(@PathVariable("page") String page) {
        return "WEB/admin/" + page;
    }

//    @GetMapping("/admin")
//    @PreAuthorize("hasRole('SUPER_ADMIN')")
//    public String adminPage() {
//        return "admin";
//    }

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
}