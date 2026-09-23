package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.User;
import mrl_sch.AuthMS.repository.UserRepository;
import mrl_sch.AuthMS.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

//    @PostMapping("/user")
//    public User testCreate(@RequestBody User user){return userRepository.save(user);}

    @PostMapping("/api/createUser")
    public User create(@RequestBody User user){
        return userService.save(user);
    }

//    @GetMapping("/api/findUserByEmail")
//    public User findUserByEmail(@RequestParam String email) {
//        return userService.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
//    }

    @GetMapping("/api/findUserByEmail")
    public ResponseEntity<User> findUserByEmail(@RequestParam String email) {
        return userService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/api/users")
    public List<User> findAll() {
        return userService.findAll();
    }

    @GetMapping("/api/user/{id}")
    public User findById(@PathVariable Long id) {
        return userService.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
    }

    @DeleteMapping("/api/deleteUser/{id}")
    public void delete(@PathVariable Long id){
        userService.deleteById(id);
    }
}
