package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.RoomDto;

import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.Room;
import com.AirBnb.airbnbApp.exception.ResourceNotFoundException;
import com.AirBnb.airbnbApp.repository.HotelRepository;
import com.AirBnb.airbnbApp.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;

    @Override
    public RoomDto createRoom(RoomDto roomDto ,Long hotelId){
        log.info("Creating a new room with hotelId: {}",hotelId );
        Room room = modelMapper.map(roomDto , Room.class);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ hotelId)
        );

        room.setHotel(hotel);
        Room savedRoom =roomRepository.save(room);
        log.info("Created a new room with id: {}", savedRoom.getId());

//        updating inventory
        if(hotel.getActive()){
            inventoryService.initializeRoomForAYear(room);
        }
        return modelMapper.map(savedRoom, RoomDto.class);

    }


    @Override
    public List<RoomDto> getAllRoom(Long hotelId){
        log.info("getting all rooms with hotelId: {}",hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ hotelId)
        );
        List<Room> rooms =  hotel.getRooms();
        return rooms.stream()
                .map(room -> modelMapper.map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomById(Long roomId){
        log.info("getting the room with id: {}",roomId);
        Room room = roomRepository.findById(roomId).orElseThrow(
                () -> new ResourceNotFoundException("room doesn't found"+ roomId)
        );
        log.info("get the room with id: {}",roomId);
        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public RoomDto updateRoom(RoomDto roomDto ,Long roomId ){
        log.info("updating the room with id: {}",roomId);
        Room room = roomRepository.findById(roomId).orElseThrow(
                () -> new ResourceNotFoundException("room doesn't found")
        );
        Room updatedRoom = modelMapper.map(roomDto, Room.class);
        updatedRoom.setId(roomId);
        Room modifiedRoom = roomRepository.save(updatedRoom);
        return modelMapper.map(modifiedRoom, RoomDto.class);
    }

    @Transactional
    @Override
    public void deleteRoomById(Long roomId){
        log.info("Deleting the room with id {}",roomId);
        Room room = roomRepository.findById(roomId).orElseThrow(
                () -> new ResourceNotFoundException("room doesn't found")
        );

        inventoryService.deleteFutureInventories(room);
        roomRepository.deleteById(roomId);
    }
}
