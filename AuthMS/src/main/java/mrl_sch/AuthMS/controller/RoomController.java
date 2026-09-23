package mrl_sch.AuthMS.controller;

import mrl_sch.AuthMS.model.Room;
import mrl_sch.AuthMS.repository.RoomRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoomController {

    private final RoomRepository roomRepository;

    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @PostMapping("/room")
    public Room addRoom(@RequestBody Room room){
        return roomRepository.save(room);
    }

    @GetMapping("/room/{id}")
    public Room getRoomById(@PathVariable Long id){
        return roomRepository.findById(id).orElse(null);
    }

    @GetMapping("/room")
    public List<Room> getAllRoom(){
        return roomRepository.findAll();
    }

    @DeleteMapping("/room/{id}")
    public void deleteRoom(@PathVariable Long id){
        roomRepository.deleteById(id);
    }
}
