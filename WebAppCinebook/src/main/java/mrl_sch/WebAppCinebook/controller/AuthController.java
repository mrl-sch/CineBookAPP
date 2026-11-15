package mrl_sch.WebAppCinebook.controller;

import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.impl.UserServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserServiceImpl userService;

    public AuthController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String getLoginPage() {
        return "WEB/user/connexion";
    }

    @PostMapping("/signup")
    public String createUser(@ModelAttribute User user) {
        try {
            userService.register(user);
        } catch (IllegalArgumentException e) {
            return "redirect:/login?signupError";
        }
        return "redirect:/login";
    }
}
