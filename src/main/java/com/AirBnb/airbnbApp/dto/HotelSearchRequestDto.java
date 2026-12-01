package com.AirBnb.airbnbApp.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HotelSearchRequestDto {

    private String city;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer roomsCount;

    private Integer pageNumber = 0;
    private Integer pageSize = 10;

}
