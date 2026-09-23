package mrl_sch.WebAppCinebook.service.client;

import mrl_sch.WebAppCinebook.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;


@FeignClient(name = "AuthMS")
public interface CinebookFeignClient {

    @PostMapping (value = "/api/createUser", consumes = "application/json")
    public ResponseEntity<User> createUser(@RequestBody User user);

    @GetMapping(value = "/api/findUserByEmail",consumes = "application/json")
    public ResponseEntity<User> findUserByEmail(@RequestParam String email);
}
