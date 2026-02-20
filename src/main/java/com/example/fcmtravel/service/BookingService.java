package com.example.fcmtravel.service;

import com.example.fcmtravel.entity.Booking;
import com.example.fcmtravel.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking){
       return bookingRepository.save(booking);
    }

    public boolean cancelBooking(Long id) {
        bookingRepository.deleteById(id);
        return true;
    }
}
