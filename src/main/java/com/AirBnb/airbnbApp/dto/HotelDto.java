package com.AirBnb.airbnbApp.dto;


import com.AirBnb.airbnbApp.entity.ContactInfo;
import lombok.Data;

@Data
public class HotelDto {

    private Long id;

    private String city;

    private String name;

    private String[] photos;

    private String[] amenities;

    private Boolean active;

    private ContactInfo contactInfo;
}
