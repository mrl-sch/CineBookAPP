package mrl_sch.WebAppCinebook.service.impl;

import mrl_sch.WebAppCinebook.model.User;
import org.springframework.stereotype.Service;

@Service
public interface IUserService {
    String register(User user);

//    User findByUserName(String username);

    User findByEmail(String email);
}
