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



    @Override
    public String register(User user) {
//        user.setRole(UserRole.USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return  cinebookFeignClient.createUser(user).getBody();

    }


//    @Override
//    public User findByUserName(String username) {
//        return cinebookFeignClient.findUserByUsername(username).getBody();
//    }

    @Override
    public User findByEmail(String email) {
        return cinebookFeignClient.findUserByUsername(email).getBody();
    }
}
