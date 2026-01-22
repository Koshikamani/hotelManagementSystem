package com.hb.hotelbooking.repository;

import com.hb.hotelbooking.model.Booking;
import com.hb.hotelbooking.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByStatus(BookingStatus status);

    List<Booking> findByUser_Id(Long userId);
}
