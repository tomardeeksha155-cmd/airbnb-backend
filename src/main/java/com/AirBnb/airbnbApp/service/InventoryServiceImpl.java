package com.AirBnb.airbnbApp.service;


import com.AirBnb.airbnbApp.dto.HotelDto;

import com.AirBnb.airbnbApp.dto.HotelMiniPriceDto;
import com.AirBnb.airbnbApp.dto.HotelSearchRequestDto;

import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.HotelMiniPrice;
import com.AirBnb.airbnbApp.entity.Inventory;
import com.AirBnb.airbnbApp.entity.Room;

import com.AirBnb.airbnbApp.repository.HotelMinPriceRepository;
import com.AirBnb.airbnbApp.repository.HotelRepository;
import com.AirBnb.airbnbApp.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;
    private final HotelRepository hotelRepository;
    private final HotelMinPriceRepository hotelMinPriceRepository;

    @Override
    public void initializeRoomForAYear(Room room)
    {
        LocalDate today = LocalDate.now();
        LocalDate endDay = today.plusYears(1);

        for(; !today.isAfter(endDay); today =today.plusDays(1)){
            Inventory inventory = Inventory.builder()
                    .room(room)
                    .hotel(room.getHotel())
                    .city(room.getHotel().getCity())
//                    .date(today)
                    .bookedCount(0)
                    .price(room.getBasePrice())
                    .surgeFactor(BigDecimal.ONE)
                    .totalCount(room.getTotalCount())
                    .closed(false)
                    .build();

            inventoryRepository.save(inventory);

        }
    }

    @Override
    public void deleteFutureInventories( Room room)
    {
        inventoryRepository.deleteByRoom(room);
    }

    @Override
    public Page<HotelMiniPriceDto> searchHotels(HotelSearchRequestDto hotelSearchRequestDto)
    {
        Pageable pageable = PageRequest.of(hotelSearchRequestDto.getPageNumber(), hotelSearchRequestDto.getPageSize() );

//comment part is the query where we are getting only hotels in which room is available for dates given by users
//        Long dayCount = ChronoUnit.DAYS.between(hotelSearchRequestDto.getCheckInDate(),hotelSearchRequestDto.getCheckOutDate()) +1;
//        Page<Hotel> hotels = inventoryRepository.findHotelsWithAvailability(hotelSearchRequestDto.getCity(),
//                hotelSearchRequestDto.getCheckInDate(),
//                hotelSearchRequestDto.getCheckOutDate(),
//                hotelSearchRequestDto.getRoomsCount(),
//                dayCount,
//                pageable);

        Page<HotelMiniPriceDto> hotels = hotelMinPriceRepository.findHotels(hotelSearchRequestDto.getCity(),
                hotelSearchRequestDto.getCheckInDate(),
                hotelSearchRequestDto.getCheckOutDate(),
                pageable);

//        return hotels.map(hotel -> modelMapper.map(hotel, HotelDto.class));
        return hotels;
    }


}
