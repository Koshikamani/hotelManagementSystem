package com.hb.hotelbooking.repository;

import com.hb.hotelbooking.model.RoomNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface RoomNumberRepository extends JpaRepository<RoomNumber,Long> {
    Optional<RoomNumber> findByNumber(int number);
}
