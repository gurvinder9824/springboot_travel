package com.example.fcmtravel.service;

import com.example.fcmtravel.entity.Hotel;
import com.example.fcmtravel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelsService {
    @Autowired
    private HotelRepository hotelRepository;

    public List<Hotel> searchAllHotels(){
        return hotelRepository.findAll();
    }
}
