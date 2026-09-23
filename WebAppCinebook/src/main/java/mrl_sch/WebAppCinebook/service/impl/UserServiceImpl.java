package mrl_sch.WebAppCinebook.service.impl;

import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.client.CinebookFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService{

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private  CinebookFeignClient cinebookFeignClient;



//    @Override
//    public User register(User user) {
//        user.setRole(User.Role.USER);
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return  cinebookFeignClient.createUser(user).getBody();
//
//    }

    @Override
    public User register(User user) {

        try {
            User existingUser = cinebookFeignClient.findUserByEmail(user.getEmail()).getBody();

            if (existingUser != null) {
                throw new IllegalArgumentException("Cet email est déjà utilisé.");
            }

        } catch (feign.FeignException.NotFound e) {
            // L'utilisateur n'existe pas : on peut continuer l'inscription.
        }

        user.setRole(User.Role.USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return cinebookFeignClient.createUser(user).getBody();
    }


//    @Override
//    public User findByUserName(String username) {
//        return cinebookFeignClient.findUserByUsername(username).getBody();
//    }

    @Override
    public User findByEmail(String email) {
        return cinebookFeignClient.findUserByEmail(email).getBody();
    }
}
