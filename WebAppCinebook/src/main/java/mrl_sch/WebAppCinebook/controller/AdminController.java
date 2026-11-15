package mrl_sch.WebAppCinebook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/{page}")
    public String admin(@PathVariable("page") String page) {
        return "WEB/admin/" + page;
    }
}
