package com.sreejon.tourmanagement.service;

import com.sreejon.tourmanagement.entity.Booking;
import com.sreejon.tourmanagement.entity.User;
import com.sreejon.tourmanagement.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;

    public BookingService(BookingRepository bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    public List<Booking> getBookingsForUser(User user) {
        return bookingRepo.findByUser(user);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepo.save(booking);
    }

    public void cancelBooking(Long bookingId) {
        bookingRepo.deleteById(bookingId);
    }
}
