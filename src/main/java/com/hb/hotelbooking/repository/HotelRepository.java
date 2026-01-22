package com.hb.hotelbooking.repository;

import com.hb.hotelbooking.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel,Long> {
    long countByCity(String city);

    // countByType
    long countByType(String type);
}
