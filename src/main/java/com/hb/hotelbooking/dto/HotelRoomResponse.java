package com.hb.hotelbooking.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HotelRoomResponse {

    private Long roomId;
    private String description;
    private String type;
    private double pricePerNight;
}

