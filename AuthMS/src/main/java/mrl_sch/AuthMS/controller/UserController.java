package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.User;
import mrl_sch.AuthMS.repository.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/user")
    public User create(@RequestBody User user){return userRepository.save(user);}
}
