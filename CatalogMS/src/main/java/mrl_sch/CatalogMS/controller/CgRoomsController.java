package mrl_sch.CatalogMS.controller;

import mrl_sch.CatalogMS.dto.RoomDTO;
import mrl_sch.CatalogMS.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class CgRoomsController {

    private final RoomService roomService;

    public CgRoomsController(RoomService roomService) {
        this.roomService = roomService;
    }


    @GetMapping
    public List<RoomDTO> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/{id}")
    public RoomDTO getRoomById(@PathVariable("id") Long id) {
        return roomService.getRoomById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomDTO createRoom(@RequestBody RoomDTO room) {
        return roomService.createRoom(room);
    }
}
