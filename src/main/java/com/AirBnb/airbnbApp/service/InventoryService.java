package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.HotelDto;

import com.AirBnb.airbnbApp.dto.HotelMiniPriceDto;
import com.AirBnb.airbnbApp.dto.HotelSearchRequestDto;
import com.AirBnb.airbnbApp.entity.Room;
import org.springframework.data.domain.Page;



public interface  InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventories( Room room);

    Page<HotelMiniPriceDto> searchHotels(HotelSearchRequestDto hotelSearchRequestDto);


}
