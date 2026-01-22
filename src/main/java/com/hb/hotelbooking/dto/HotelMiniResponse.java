package com.hb.hotelbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;


    @Getter
    @AllArgsConstructor
    public class HotelMiniResponse {

        private Long id;
        private String name;
        private String city;
    }

