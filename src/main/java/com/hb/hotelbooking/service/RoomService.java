package com.hb.hotelbooking.service;

import com.hb.hotelbooking.dto.*;
import com.hb.hotelbooking.model.Hotel;
import com.hb.hotelbooking.model.Room;
import com.hb.hotelbooking.model.RoomNumber;
import com.hb.hotelbooking.repository.HotelRepository;
import com.hb.hotelbooking.repository.RoomNumberRepository;
import com.hb.hotelbooking.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final RoomRepository roomRepo;
    private final HotelRepository hotelRepo;
    private final RoomNumberRepository roomNumberRepo;

    public RoomService(RoomRepository roomRepo, HotelRepository hotelRepo,
                       RoomNumberRepository roomNumberRepo) {
        this.roomRepo = roomRepo;
        this.hotelRepo = hotelRepo;
        this.roomNumberRepo = roomNumberRepo;
    }

    // ---------- CRUD ----------

    public RoomResponse createRoom(Room room) {

        Hotel hotel = hotelRepo.findById(room.getHotel().getId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        room.setHotel(hotel);
        Room saved = roomRepo.save(room);

        return new RoomResponse(
                saved.getId(),                 // room id
                saved.getDescription(),
                saved.getType().name(),
                hotel.getId(),                 // ✅ hotel id (FIX)
                hotel.getName()                // hotel name
        );
    }


    public Room updateRoom(Long id, Room roomData) {
        Room room = roomRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setType(roomData.getType());
        room.setDescription(roomData.getDescription());
//        room.setRoomNumbers(roomData.getRoomNumbers());

        return roomRepo.save(room);
    }

    public void deleteRoom(Long id) {
        roomRepo.deleteById(id);
    }

    public RoomDetailResponse getRoom(Long id) {
        Room room =roomRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        HotelMiniResponse hotelDto=new HotelMiniResponse(
                room.getHotel().getId(),
                room.getHotel().getName(),
                room.getHotel().getCity()
        );
        List<RoomNumberResponse> roomNumberDtos=room.getRoomNumbers()
                .stream().map(rn->new RoomNumberResponse(
                        rn.getId(),
                        rn.getNumber(),
                        rn.getUnavailableDates()
                )).toList();
        return new RoomDetailResponse(
                room.getId(),
                room.getDescription(),
                room.getType().name(),
                room.getType().getPricePerNight(),
                hotelDto,
                roomNumberDtos
        );

    }

    public List<RoomListResponse> getRooms() {
        return roomRepo.findAll().stream()
                .map(room -> new RoomListResponse(
                        room.getId(),
                        room.getDescription(),
                        room.getType().name(),
                        room.getHotel().getId(),
                        room.getHotel().getName(),
                        room.getHotel().getCity()
                ))
                .toList();
    }

    // ---------- IMPORTANT PART ----------

    // THIS is what your controller is calling
    public List<LocalDate> getUnavailableDates(Long roomNumberId) {
        RoomNumber roomNumber = roomNumberRepo.findById(roomNumberId)
                .orElseThrow(() -> new RuntimeException("RoomNumber not found"));

        return roomNumber.getUnavailableDates();
    }

    public void updateRoomAvailability(int roomNumber,
                                       List<LocalDate> dates) {

        RoomNumber rn = roomNumberRepo.findByNumber(roomNumber)
                .orElseThrow(() -> new RuntimeException("RoomNumber not found"));

        rn.getUnavailableDates().addAll(dates);
        roomNumberRepo.save(rn);
    }
}