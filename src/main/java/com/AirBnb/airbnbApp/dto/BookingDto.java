package com.AirBnb.airbnbApp.dto;

import com.AirBnb.airbnbApp.entity.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingDto {

    private Long id;
    private BookingStatus bookingStatus;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private User user;
    private Integer roomCount;
    private Set<GuestDto> guests;
}
