package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.HotelDto;
import com.AirBnb.airbnbApp.dto.HotelInfoDto;


public interface HotelService {

    HotelDto createNewHotel(HotelDto hotel);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(HotelDto hotel, Long id);

    void deleteHotelById(Long id);

    void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfo(Long hotelId);
}
