package mrl_sch.WebAppCinebook.service.impl;

import mrl_sch.WebAppCinebook.model.User;
import org.springframework.stereotype.Service;


public interface IUserService {
    User register(User user);

//    User findByUserName(String username);

    User findByEmail(String email);
}
