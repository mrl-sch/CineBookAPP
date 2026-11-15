package mrl_sch.WebAppCinebook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LegalController {

    @GetMapping("/mentions-legales")
    public String mentionsLegales() {
        return "WEB/legal/mentions-legales";
    }

    @GetMapping("/cgu")
    public String cgu() {
        return "WEB/legal/cgu";
    }

    @GetMapping("/confidentialite")
    public String confidentialite() {
        return "WEB/legal/confidentialite";
    }
}
