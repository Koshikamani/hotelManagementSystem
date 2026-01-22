package com.hb.hotelbooking.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@AllArgsConstructor
public class RoomNumberResponse {

    private Long id;
    private int number;
    private List<LocalDate> unavailableDates;
}
