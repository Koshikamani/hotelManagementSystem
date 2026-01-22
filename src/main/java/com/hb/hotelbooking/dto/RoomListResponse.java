package com.hb.hotelbooking.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RoomListResponse {

    private Long id;
    private String description;
    private String type;

    private Long hotelId;
    private String hotelName;
    private String city;
}

