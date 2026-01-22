package com.hb.hotelbooking.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class HotelDetailResponse {
    private Long id;
    private String name;
    private String type;
    private String city;
    private List<HotelRoomResponse> rooms;
}
