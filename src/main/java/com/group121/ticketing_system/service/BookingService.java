package com.group121.ticketing_system.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.group121.ticketing_system.model.Booking;

@Service
public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();

    public Booking createBooking(Booking booking) {
        bookings.add(booking);
        return booking;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public Booking updateBooking(String id, Booking updatedBooking) {
        for (Booking booking : bookings) {
            if (booking.getId().equals(id)) {
                booking.setUserId(updatedBooking.getUserId());
                booking.setEventId(updatedBooking.getEventId());
                booking.setSeatCount(updatedBooking.getSeatCount());
                return booking;
            }
        }
        return null;
    }

    public boolean deleteBooking(String id) {
        return bookings.removeIf(booking -> booking.getId().equals(id));
    }

}
