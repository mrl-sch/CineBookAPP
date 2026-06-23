package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.User;
import mrl_sch.AuthMS.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    @PostMapping("/user")
//    public User testCreate(@RequestBody User user){return userRepository.save(user);}

    @PostMapping("/api/createUser")
    public User create(@RequestBody User user){
        return userRepository.save(user);
    }

    @GetMapping("/api/findUserByEmail")
    public User findUserByEmail(@RequestParam String email){
        return  userRepository.findUserByEmail(email).get();
    }

    @DeleteMapping("/api/deleteUser")
    public void delete(@PathVariable Long id){
        userRepository.deleteById(id);
    }
}
