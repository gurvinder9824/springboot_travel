package com.example.fcmtravel.controller;

import com.example.fcmtravel.entity.Hotel;
import com.example.fcmtravel.repository.FlightRepository;
import com.example.fcmtravel.repository.HotelRepository;
import com.example.fcmtravel.service.HotelsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HotelController.class)
public class HotelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HotelsService hotelsService;

    @MockitoBean
    private HotelRepository hotelRepository;

    @MockitoBean
    private FlightRepository flightRepository;

    @Test
    void test() throws Exception {
        List<Hotel> hotels = new ArrayList<>();
        Hotel hotel = new Hotel("Test Hotel", "Test Address");
        hotels.add(hotel);
        when(hotelsService.searchAllHotels()).thenReturn(hotels);

        mockMvc.perform(get("/hotels/search"))
                .andExpect(status().isOk());
    }
}
