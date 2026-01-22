package com.hb.hotelbooking.service;

import com.hb.hotelbooking.dto.*;
import com.hb.hotelbooking.model.Hotel;
import com.hb.hotelbooking.model.Room;
import com.hb.hotelbooking.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }

    // ---------- CRUD ----------
    public Hotel createHotel(Hotel hotel) {
        return repo.save(hotel);
    }

    public Hotel updateHotel(Long id, Hotel hotelData) {
        Hotel hotel = repo.findById(id).orElseThrow();
        hotel.setName(hotelData.getName());
        hotel.setCity(hotelData.getCity());
        hotel.setType(hotelData.getType());
        return repo.save(hotel);
    }

    public void deleteHotel(Long id) {
        repo.deleteById(id);
    }

    public HotelDetailResponse getHotel(Long id) {
        Hotel hotel= repo.findById(id).orElseThrow(()->new RuntimeException("hotel not found"));
        List<HotelRoomResponse> roomDtos=hotel.getRooms().stream()
                .map(room -> new HotelRoomResponse(
                        room.getId(),
                        room.getDescription(),
                        room.getType().name(),
                        room.getType().getPricePerNight()
                ))
                .toList();
        return new HotelDetailResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getType(),
                hotel.getCity(),
                roomDtos
        );
    }

    public List<HotelListResponse> getHotels() {
        return repo.findAll().stream()
                .map(hotel -> new HotelListResponse(
                        hotel.getId(),
                        hotel.getName(),
                        hotel.getType(),
                        hotel.getCity(),
                        hotel.getRooms() == null ? 0 : hotel.getRooms().size()
                ))
                .toList();
    }

    // ---------- NEW FEATURES ----------

    // SAME AS Node: countByCity
    public List<Long> countByCity(List<String> cities) {
        List<Long> counts = new ArrayList<>();
        for (String city : cities) {
            counts.add(repo.countByCity(city));
        }
        return counts;
    }

    // Get rooms of a hotel (Node: getHotelRooms)
    public List<HotelRoomResponse> getHotelRooms(Long hotelId) {
        Hotel hotel = repo.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        return hotel.getRooms().stream()
                .map(room -> new HotelRoomResponse(
                        room.getId(),
                        room.getDescription(),
                        room.getType().name(),
                        room.getType().getPricePerNight()
                ))
                .toList();
    }


    // SAME AS Node: countByType
    public List<Map<String, Object>> countByType() {
        String[] types = {"hotel", "apartment", "resort", "villa", "cabin"};

        List<Map<String, Object>> result = new ArrayList<>();

        for (String type : types) {
            Map<String, Object> map = new HashMap<>();
            map.put("type", type);
            map.put("count", repo.countByType(type));
            result.add(map);
        }

        return result;
    }
}
