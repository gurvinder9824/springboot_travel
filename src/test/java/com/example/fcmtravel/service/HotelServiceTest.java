package com.example.fcmtravel.service;

import com.example.fcmtravel.entity.Hotel;
import com.example.fcmtravel.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @InjectMocks
    private HotelsService hotelsService;

    @Test
    void testService() {
     // 1. Arrange
        List<Hotel> hotels = new ArrayList<>();
        Hotel hotel = new Hotel("Test Hotel", "Test Address");
        hotels.add(hotel);
        when(hotelRepository.findAll()).thenReturn(hotels);

     // 2. Act
        List<Hotel> list = hotelsService.searchAllHotels();

     // 3. Assert
        assertNotNull(list);
        verify(hotelRepository, times(1)).findAll();
        assertThat(list).hasSize(1);
        assertEquals("Test Hotel", list.get(0).getName());
    }
}
