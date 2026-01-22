package com.hb.hotelbooking.controller;

import com.hb.hotelbooking.dto.HotelDetailResponse;
import com.hb.hotelbooking.dto.HotelListResponse;
import com.hb.hotelbooking.dto.HotelRoomResponse;
import com.hb.hotelbooking.model.Hotel;
import com.hb.hotelbooking.model.Room;
import com.hb.hotelbooking.service.HotelService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    // ---------- CRUD ----------
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return service.createHotel(hotel);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Hotel updateHotel(@PathVariable Long id, @RequestBody Hotel hotel) {
        return service.updateHotel(id, hotel);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteHotel(@PathVariable Long id) {
        service.deleteHotel(id);
        return "Hotel deleted";
    }

    @GetMapping("/{id}")
    public HotelDetailResponse getHotel(@PathVariable Long id) {
        return service.getHotel(id);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<HotelListResponse> getHotels() {
        return service.getHotels();
    }

    // ---------- NEW ENDPOINTS ----------

    // SAME AS: /api/hotels/countByCity?cities=delhi,mumbai
    @GetMapping("/countByCity")
    public List<Long> countByCity(@RequestParam String cities) {
        List<String> cityList = Arrays.asList(cities.split(","));
        return service.countByCity(cityList);
    }

    // SAME AS: /api/hotels/countByType
    @GetMapping("/countByType")
    public List<Map<String, Object>> countByType() {
        return service.countByType();
    }


    @GetMapping("/room/{id}")
    public List<HotelRoomResponse> getHotelRooms(@PathVariable Long id) {
        return service.getHotelRooms(id);
    }

}
