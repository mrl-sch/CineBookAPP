package mrl_sch.WebAppCinebook.service;

import mrl_sch.WebAppCinebook.service.client.CinebookFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private CinebookFeignClient cinebookFeignClient;
}
