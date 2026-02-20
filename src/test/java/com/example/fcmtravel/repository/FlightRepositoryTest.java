package com.example.fcmtravel.repository;

import com.example.fcmtravel.entity.Flight;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class FlightRepositoryTest {

    @Autowired
    private FlightRepository flightRepository;

    @Test
    void searchFlights() {
        int size = flightRepository.findAll().size();
        //prepare
        flightRepository.save(new Flight("TEST101", "Test Airways", "New Delhi",
                "London", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));

        //act
        List<Flight> flights =  flightRepository.findAll();

        // assert
        assertThat(flights).hasSize(size+1);
        assertThat(flights.get(size).getName()).isEqualTo("TEST101");
    }
}
