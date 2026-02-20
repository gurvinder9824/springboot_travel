package com.example.fcmtravel.repository;

import com.example.fcmtravel.entity.Booking;
import com.example.fcmtravel.entity.Flight;
import com.example.fcmtravel.entity.Hotel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Test
    void testBookings() {
        // prepare
        Hotel hotel = hotelRepository.save(new Hotel("Wilson", "Near IFFCO Metro"));
        Flight flight = flightRepository.save(new Flight("TEST101", "Test Airways", "New Delhi",
                "London", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));

        Booking booking = new Booking();
        booking.setDate(LocalDate.now());
        booking.setHotel(hotel);
        booking.setFlight(flight);
        bookingRepository.save(booking);

        // act
        List<Booking> list = bookingRepository.findAll();

        // assert
        assertThat(list).hasSize(1);
    }
}
