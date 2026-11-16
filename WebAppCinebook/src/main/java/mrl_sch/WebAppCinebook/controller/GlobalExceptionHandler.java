package mrl_sch.WebAppCinebook.controller;

import feign.FeignException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FeignException.class)
    public String handleFeignException(FeignException e, Model model, HttpServletResponse response) {
        int status = switch (e.status()) {
            case 404 -> 404;
            case -1, 503 -> 503;
            default -> 500;
        };
        response.setStatus(status);
        model.addAttribute("status", status);
        return "error";
    }
}
