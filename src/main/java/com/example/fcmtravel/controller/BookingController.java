package com.example.fcmtravel.controller;

import com.example.fcmtravel.entity.Booking;
import com.example.fcmtravel.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping
    public ResponseEntity<List<Booking>> getAll(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(bookingService.findAll());
    }

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking){
        Booking savedEntity = bookingService.createBooking(booking);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedEntity);
    }

    @PutMapping(path = "/{id}/cancel")
    public ResponseEntity<Boolean> cancelBooking(@PathVariable Long id){
        boolean deleted = bookingService.cancelBooking(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(deleted);
    }
}
