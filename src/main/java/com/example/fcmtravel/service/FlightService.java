package com.example.fcmtravel.service;

import com.example.fcmtravel.entity.Flight;
import com.example.fcmtravel.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {
    @Autowired
    private FlightRepository flightRepository;

    public List<Flight> searchFlights(){
        return flightRepository.findAll();
    }

}
