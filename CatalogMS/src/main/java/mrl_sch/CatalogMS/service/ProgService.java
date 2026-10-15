package mrl_sch.CatalogMS.service;

import mrl_sch.CatalogMS.dto.MovieDTO;
import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.service.client.AuthFeignClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class ProgService {

    private final AuthFeignClient authFeignClient;

    public ProgService(AuthFeignClient authFeignClient) {
        this.authFeignClient = authFeignClient;
    }

    public List<ProgDTO> getUpCommingProg(List<ProgDTO> listProg){

       return listProg.stream()
                .filter(prog -> prog.getStartTime().isAfter(LocalDateTime.now()))
                .sorted(Comparator.comparing(ProgDTO::getStartTime))
                .toList();


    }
}
