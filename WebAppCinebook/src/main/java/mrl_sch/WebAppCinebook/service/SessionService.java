package mrl_sch.WebAppCinebook.service;

import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.impl.UserServiceImpl;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SessionService {
    private final UserServiceImpl userServiceImpl;

    public SessionService(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }
    public User sessionuser() {
        org.springframework.security.core.userdetails.User springUser =
                (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userServiceImpl.findByEmail(springUser.getUsername());
    }
}
