package com.hb.hotelbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class RoomDetailResponse {

    private Long id;
    private String description;
    private String type;
    private double pricePerNight;

    private HotelMiniResponse hotel;
    private List<RoomNumberResponse> roomNumbers;
}
