package com.example.fcmtravel.service;

import com.example.fcmtravel.entity.Flight;
import com.example.fcmtravel.repository.FlightRepository;
import com.example.fcmtravel.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;

    @Test
    void test(){
        // Arrange
        List<Flight> flightList = new ArrayList<>();
        Flight flight1 = new Flight("TEST101", "Jet Airways", "New Delhi",
                "London", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2));
        flightList.add(flight1);
        when(flightRepository.findAll()).thenReturn(flightList);

        // Act
        List<Flight> result = flightService.searchFlights();

        // Assert
        assertNotNull(result);
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("TEST101");
    }

}
