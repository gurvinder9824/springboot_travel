package com.example.fcmtravel.controller;

import com.example.fcmtravel.entity.Flight;
import com.example.fcmtravel.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping(path = "/search")
    public ResponseEntity<List<Flight>> searchFlights(){
        return ResponseEntity.ok(flightService.searchFlights());
    }
}
