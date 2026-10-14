package mrl_sch.WebAppCinebook.controller;

import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.impl.UserServiceImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebAppController {

    private final UserServiceImpl userService;
    public static final String USER_LOGIN = "email";

    public WebAppController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String getindexPage(Model model, @AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        model.addAttribute(USER_LOGIN, username);
        model.addAttribute("username", username);
        return "index";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public String adminPage() {
        return "admin";
    }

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


//package mrl_sch.WebAppCinebook.controller;
//
//import mrl_sch.WebAppCinebook.model.User;
//import mrl_sch.WebAppCinebook.service.impl.UserServiceImpl;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//
//@Controller
//public class WebAppController {
//
//    private final UserServiceImpl userService;
//
//    public WebAppController(UserServiceImpl userService) {
//        this.userService = userService;
//    }
//
//    @GetMapping("/")
//    public String getindexPage() {
//        return "index";
//    }
//
//    @GetMapping("/login")
//    public String getLoginPage(Model model) {
//        model.addAttribute("user", new User());
//        return "signin";
//    }
//
//    @PostMapping("/signup")
//    public String createUser(@ModelAttribute User user) {
//        System.out.println(">>> EMAIL: " + user.getEmail());
//        userService.register(user);
//        return "redirect:/login";
//    }
//}