package com.example.fcmtravel.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String company;
    private String flightFrom;
    private String flightTo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime departureTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime arrivalTime;

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Booking> bookings;

    public Flight(String name,
                  String company,
                  String flightFrom,
                  String flightTo,
                  LocalDateTime departureTime,
                  LocalDateTime arrivalTime){
        this.name=name;
        this.company=company;
        this.flightFrom=flightFrom;
        this.flightTo=flightTo;
        this.departureTime=departureTime;
        this.arrivalTime=arrivalTime;
    }

    public String getName(){
        return name;
    }
}
