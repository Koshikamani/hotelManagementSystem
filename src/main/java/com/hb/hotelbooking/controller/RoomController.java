package com.hb.hotelbooking.controller;

import com.hb.hotelbooking.dto.RoomDetailResponse;
import com.hb.hotelbooking.dto.RoomListResponse;
import com.hb.hotelbooking.dto.RoomResponse;
import com.hb.hotelbooking.model.Room;
import com.hb.hotelbooking.service.RoomService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public RoomResponse createRoom(@RequestBody Room room) {
        return service.createRoom(room);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room room) {
        return service.updateRoom(id, room);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Long id) {
        service.deleteRoom(id);
        return "Room deleted";
    }

    @GetMapping("/{id}")
    public RoomDetailResponse getRoom(@PathVariable Long id) {
        return service.getRoom(id);
    }

    @GetMapping
    public List<RoomListResponse> getRooms() {
        return service.getRooms();
    }
    @GetMapping("/unavailable-dates/{roomNumberId}")
    public List<LocalDate> getUnavailableDates(
            @PathVariable Long roomNumberId) {
        return service.getUnavailableDates(roomNumberId);
    }


    @PutMapping("/room-numbers/{number}/availability")
    public String updateRoomAvailability(
            @PathVariable int number,
            @RequestBody List<LocalDate> dates) {

        service.updateRoomAvailability(number, dates);
        return "Room availability updated";
    }

}

