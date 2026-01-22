package com.hb.hotelbooking.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "room_numbers")
@Getter
@Setter
public class RoomNumber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int number;

    @ElementCollection
    @CollectionTable(
            name = "room_number_unavailable_dates",
            joinColumns = @JoinColumn(name = "room_number_id")
    )
    @Column(name = "unavailable_date", nullable = false)
    private List<LocalDate> unavailableDates;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
}
