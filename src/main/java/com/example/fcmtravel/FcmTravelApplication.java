package com.example.fcmtravel;

import com.example.fcmtravel.entity.Flight;
import com.example.fcmtravel.entity.Hotel;
import com.example.fcmtravel.repository.FlightRepository;
import com.example.fcmtravel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class FcmTravelApplication implements ApplicationRunner {
	@Autowired
	private HotelRepository hotelRepository;

	@Autowired
	private FlightRepository flightRepository;

	public static void main(String[] args) {
		SpringApplication.run(FcmTravelApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// insert data into tables for querying
		hotelRepository.save(new Hotel("Leela", "Near Kapesahera Border, Gurugram"));
		hotelRepository.save(new Hotel("Hayaat", "xyz, Gurugram"));
		hotelRepository.save(new Hotel("Wilson", "near Huda City Center, Gurugram"));
		hotelRepository.save(new Hotel("Raddison", "near Green Park, Noida"));

		flightRepository.save(new Flight("JET101", "Jet Airways", "New Delhi",
				"London", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));
		flightRepository.save(new Flight("AIR102", "Air India", "Chennai",
				"Amsterdam", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));
		flightRepository.save(new Flight("BOEING7", "BOEING", "Amritsar",
				"British Columbia", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));
		flightRepository.save(new Flight("VISTARA567", "Vistara", "New Delhi",
				"Dubai", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));
	}
}
