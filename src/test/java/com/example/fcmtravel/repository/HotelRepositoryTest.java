package com.example.fcmtravel.repository;

import com.example.fcmtravel.entity.Hotel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


@DataJpaTest
public class HotelRepositoryTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Test
    void searchHotel(){
        // using size because some data is inserted at the start of application
        // want to exclude that
        int size = hotelRepository.findAll().size();

        // save data
        hotelRepository.save(new Hotel("Leela", "Near Ambiance Mall"));
        hotelRepository.save(new Hotel("Wilson", "Near IFFCO Metro"));

        // act
        List<Hotel> hotels = hotelRepository.findAll();

        // assert
        assertThat(hotels).hasSize(size+2);
        assertThat(hotels.get(size).getName()).isEqualTo("Leela");
    }
}
