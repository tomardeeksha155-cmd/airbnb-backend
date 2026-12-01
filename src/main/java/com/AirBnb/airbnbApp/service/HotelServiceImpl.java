package com.AirBnb.airbnbApp.service;


import com.AirBnb.airbnbApp.dto.HotelDto;
import com.AirBnb.airbnbApp.dto.HotelInfoDto;
import com.AirBnb.airbnbApp.dto.RoomDto;
import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.Room;
import com.AirBnb.airbnbApp.exception.ResourceNotFoundException;
import com.AirBnb.airbnbApp.repository.HotelRepository;
import com.AirBnb.airbnbApp.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.internal.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    private final RoomRepository roomRepository;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto){
        log.info("Creating new hotel with name: {}", hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto , Hotel.class);
        hotel.setActive(false);
        Hotel savedHotel =hotelRepository.save(hotel);
        log.info("Created a new hotel with id: {}", hotel.getId());
        return modelMapper.map(savedHotel, HotelDto.class);

    }

    @Override
    public HotelDto getHotelById(Long id)
    {
        log.info("getting the hotel with id: {}",id);
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ id)
        );
        log.info("get the hotel with id: {}",id);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelInfoDto getHotelInfo(Long hotelId)
    {
        log.info("getting the hotel with id: {}",hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ hotelId)
        );

        List<RoomDto> rooms = hotel.getRooms().stream().map(room -> modelMapper.map(room, RoomDto.class)).toList();
        return new HotelInfoDto(modelMapper.map(hotel, HotelDto.class),rooms);

    }

    @Override
    public HotelDto updateHotelById(HotelDto updatedHotel, Long id){
        log.info("updating the hotel with id: {}",id);
        Hotel hotelToBeUpdated = hotelRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ id)
        );
        Hotel hotel = modelMapper.map(updatedHotel, Hotel.class);
        hotel.setId(id);
        Hotel modifiedHotel = hotelRepository.save(hotel);
        return modelMapper.map(modifiedHotel, HotelDto.class);

    }

    @Override
    @Transactional
    public void deleteHotelById(Long id){
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ id)
        );


        for(Room room : hotel.getRooms()){
            inventoryService.deleteFutureInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(id);

    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId){
        log.info("activating the hotel with id: {}",hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ hotelId)
        );
        hotel.setActive(true);

//        assuming doing once updating inventory

        for(Room room : hotel.getRooms()){
           inventoryService.initializeRoomForAYear(room);
        }
    }
}
