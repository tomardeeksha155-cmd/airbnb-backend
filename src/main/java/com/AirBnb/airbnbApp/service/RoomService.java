package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDto createRoom(RoomDto room , Long hotelId);

    List<RoomDto> getAllRoom(Long hotelId);

    RoomDto getRoomById(Long roomId);

    RoomDto updateRoom(RoomDto room ,Long roomId );

    void deleteRoomById(Long roomId);
}
