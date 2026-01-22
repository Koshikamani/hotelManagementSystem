package com.hb.hotelbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HotelListResponse {
    private Long id;
    private String name;
    private String type;
    private String city;
    private int roomCount;

}
