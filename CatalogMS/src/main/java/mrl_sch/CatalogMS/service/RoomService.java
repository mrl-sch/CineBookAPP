package mrl_sch.CatalogMS.service;



import mrl_sch.CatalogMS.dto.RoomDTO;
import mrl_sch.CatalogMS.service.client.AuthFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final AuthFeignClient authFeignClient;

    public RoomService(AuthFeignClient authFeignClient) {
        this.authFeignClient = authFeignClient;
    }

    public List<RoomDTO> getAllRooms(){
        List<RoomDTO> allRooms = authFeignClient.getAllRooms();
        return allRooms;
    }

    public RoomDTO createRoom(RoomDTO roomDTO){
        return authFeignClient.createRoom(roomDTO);
    }

    public RoomDTO getRoomById(Long id){
        return authFeignClient.getRoomById(id);
    }


}
