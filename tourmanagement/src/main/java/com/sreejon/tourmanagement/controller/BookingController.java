package com.sreejon.tourmanagement.controller;

import com.sreejon.tourmanagement.entity.Booking;
import com.sreejon.tourmanagement.entity.User;
import com.sreejon.tourmanagement.service.BookingService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // USER or ADMIN can view bookings for a given user
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsForUser(@PathVariable Long userId) {
        User user = new User();
        user.setId(userId);
        return bookingService.getBookingsForUser(user);
    }

    // USER or ADMIN can create bookings
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    // USER or ADMIN can cancel their booking
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @DeleteMapping("/{bookingId}")
    public void cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
    }
}
