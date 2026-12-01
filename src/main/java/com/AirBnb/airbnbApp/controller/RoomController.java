package com.AirBnb.airbnbApp.controller;


import com.AirBnb.airbnbApp.dto.RoomDto;
import com.AirBnb.airbnbApp.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/hotels")
public class RoomController {

    private final RoomService roomService;

    @GetMapping("/rooms/{roomId}")
    public ResponseEntity<RoomDto> getRoomById(Long roomId){
        RoomDto room = roomService.getRoomById(roomId);
        return ResponseEntity.ok(room);
    }

    @PostMapping("/{hotelId}/rooms")
    public ResponseEntity<RoomDto> createRoom(@RequestBody RoomDto roomDto, Long hotelId){
        RoomDto room = roomService.createRoom(roomDto, hotelId);
        return new ResponseEntity<>(room , HttpStatus.CREATED);
    }


    @GetMapping("/{hotelId}/rooms")
    public ResponseEntity<List<RoomDto>> getHotelAllRoom(Long hotelId){
        List<RoomDto> rooms = roomService.getAllRoom(hotelId);
        return ResponseEntity.ok(rooms);
    }

    @PatchMapping("/{hotelId}/rooms/{roomId}")
    public ResponseEntity<RoomDto> updateRoom(RoomDto roomDto ,Long roomId){
        RoomDto room = roomService.updateRoom(roomDto,roomId);
        return ResponseEntity.ok(room);
    }



    @DeleteMapping("/{hotelId}/rooms/{roomId}")
    public ResponseEntity<Void> deleteHotel(Long roomId){
        roomService.deleteRoomById(roomId);
        return ResponseEntity.noContent().build();
    }



}
