package com.hb.hotelbooking.controller;

import com.hb.hotelbooking.model.Booking;
import com.hb.hotelbooking.service.BookingService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // 👤 USER: request booking
    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public Booking createBooking(Authentication auth,
                                 @RequestParam Long roomNumberId,
                                 @RequestParam LocalDate checkIn,
                                 @RequestParam LocalDate checkOut) {

        Long userId = Long.parseLong(auth.getName());
        return service.createBooking(userId, roomNumberId, checkIn, checkOut);
    }

    // 👤 USER: my bookings
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/my")
    public List<Booking> myBookings(Authentication auth) {
        Long userId = Long.parseLong(auth.getName());
        return service.getMyBookings(userId);
    }

    // ADMIN: view pending
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/pending")
    public List<Booking> pendingBookings() {
        return service.getPendingBookings();
    }

    //ADMIN: approve
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/approve")
    public Booking approve(@PathVariable Long id) {
        return service.approveBooking(id);
    }

    //ADMIN: reject
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/reject")
    public Booking reject(@PathVariable Long id) {
        return service.rejectBooking(id);
    }

    //  USER: cancel
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/{id}/cancel")
    public Booking cancel(@PathVariable Long id,
                          Authentication auth) {
        Long userId = Long.parseLong(auth.getName());
        return service.cancelBooking(id, userId);
    }
}

