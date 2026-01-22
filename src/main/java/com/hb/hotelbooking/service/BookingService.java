package com.hb.hotelbooking.service;

import com.hb.hotelbooking.model.*;
import com.hb.hotelbooking.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final RoomNumberRepository roomNumberRepo;
    private final UserRepository userRepo;

    public BookingService(BookingRepository bookingRepo,
                          RoomNumberRepository roomNumberRepo,
                          UserRepository userRepo) {
        this.bookingRepo = bookingRepo;
        this.roomNumberRepo = roomNumberRepo;
        this.userRepo = userRepo;
    }

    // ---------- USER: request booking ----------
    public Booking createBooking(Long userId,
                                 Long roomNumberId,
                                 LocalDate checkIn,
                                 LocalDate checkOut) {

        if (!checkIn.isBefore(checkOut)) {
            throw new RuntimeException("Check-in must be before check-out");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RoomNumber roomNumber = roomNumberRepo.findById(roomNumberId)
                .orElseThrow(() -> new RuntimeException("RoomNumber not found"));

        List<LocalDate> blocked =
                roomNumber.getUnavailableDates() == null
                        ? new ArrayList<>()
                        : roomNumber.getUnavailableDates();

        LocalDate date = checkIn;
        while (date.isBefore(checkOut)) {
            if (blocked.contains(date)) {
                throw new RuntimeException("Room not available for selected dates");
            }
            date = date.plusDays(1);
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoomNumber(roomNumber);
        booking.setCheckIn(checkIn);
        booking.setCheckOut(checkOut);
        booking.setStatus(BookingStatus.PENDING);
        booking.setTotalPrice(0);

        return bookingRepo.save(booking);
    }

    public List<Booking> getMyBookings(Long userId) {
        return bookingRepo.findByUser_Id(userId);
    }

    public List<Booking> getPendingBookings() {
        return bookingRepo.findByStatus(BookingStatus.PENDING);
    }

    public Booking approveBooking(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be approved");
        }

        RoomNumber rn = booking.getRoomNumber();
        if (rn.getUnavailableDates() == null) {
            rn.setUnavailableDates(new ArrayList<>());
        }

        LocalDate date = booking.getCheckIn();
        while (date.isBefore(booking.getCheckOut())) {
            rn.getUnavailableDates().add(date);
            date = date.plusDays(1);
        }

        roomNumberRepo.save(rn);

        long nights = ChronoUnit.DAYS.between(
                booking.getCheckIn(),
                booking.getCheckOut()
        );

        double price = nights *
                booking.getRoomNumber()
                        .getRoom()
                        .getType()
                        .getPricePerNight();

        booking.setTotalPrice(price);
        booking.setStatus(BookingStatus.APPROVED);

        return bookingRepo.save(booking);
    }

    public Booking rejectBooking(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.REJECTED);
        return bookingRepo.save(booking);
    }

    public Booking cancelBooking(Long bookingId, Long userId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getId().equals(userId)) {
            throw new RuntimeException("Not allowed");
        }

        if (booking.getStatus() == BookingStatus.APPROVED) {
            throw new RuntimeException("Approved booking cannot be cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(booking);
    }
}
