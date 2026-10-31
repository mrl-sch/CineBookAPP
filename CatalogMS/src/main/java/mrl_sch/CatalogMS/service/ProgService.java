package mrl_sch.CatalogMS.service;

import mrl_sch.CatalogMS.dto.MovieDTO;
import mrl_sch.CatalogMS.dto.ProgDTO;
import mrl_sch.CatalogMS.service.client.AuthFeignClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

@Service
public class ProgService {

    private final AuthFeignClient authFeignClient;

    public ProgService(AuthFeignClient authFeignClient) {
        this.authFeignClient = authFeignClient;
    }

    public List<ProgDTO> getUpcomingProgs(){
       List<ProgDTO> allProgs = authFeignClient.getAllProgs();
       return filterUpcoming(allProgs, LocalDateTime.now());
    }

    List<ProgDTO> filterUpcoming (List<ProgDTO> progs, LocalDateTime now){
        return progs.stream()
                .filter(prog -> prog.getStartTime().isAfter(now))
                .sorted(Comparator.comparing(ProgDTO::getStartTime))
                .toList();
    }

    public List<ProgDTO> getUpcomingProgsByMovie(Long movieId) {
        return filterUpcoming(authFeignClient.getProgsByMovie(movieId), LocalDateTime.now());
    }

    public ProgDTO getProgById(Long id) {
        return authFeignClient.getProgById(id);
    }

    public ProgDTO createProg(ProgDTO prog) {
        return authFeignClient.createProg(prog);
    }

    public void deleteProg(Long id) {
        authFeignClient.deleteProg(id);
    }
}
