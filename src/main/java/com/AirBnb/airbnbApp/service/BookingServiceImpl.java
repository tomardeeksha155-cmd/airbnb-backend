package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.BookingDto;
import com.AirBnb.airbnbApp.dto.BookingRequestDto;
import com.AirBnb.airbnbApp.dto.GuestDto;
import com.AirBnb.airbnbApp.entity.*;
import com.AirBnb.airbnbApp.exception.ResourceNotFoundException;
import com.AirBnb.airbnbApp.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class BookingServiceImpl implements  BookingService{
    private final InventoryRepository inventoryRepository;
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final BookingRepository bookingRepository;
    private final GuestRepository guestRepository;

    @Override
    @Transactional
    public BookingDto initiateBooking(BookingRequestDto bookingRequest)
    {
        Hotel hotel = hotelRepository.findById(bookingRequest.getHotelId()).orElseThrow(
                () -> new ResourceNotFoundException("Hotel didn't exist with id"+ bookingRequest.getHotelId())
        );

        Room room = roomRepository.findById(bookingRequest.getRoomId()).orElseThrow(
                () -> new ResourceNotFoundException("room doesn't found")
        );
        List<Inventory> inventoryList = inventoryRepository.initiateBooking(bookingRequest.getCity(),
                bookingRequest.getRoomId(),
                bookingRequest.getCheckInDate(),
                bookingRequest.getCheckOutDate(),
                bookingRequest.getRoomsCount());

        long dateCount = ChronoUnit.DAYS.between(bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate()) + 1;

        if(inventoryList.size() != dateCount){
            throw new IllegalStateException("Room is not available anymore");
        }

        for(Inventory inventory : inventoryList ){
            inventory.setReservedCount(inventory.getReservedCount()+ bookingRequest.getRoomsCount());
        }

        inventoryRepository.saveAll(inventoryList);

        Booking booking = Booking.builder()
                .status(BookingStatus.Reserved)
                .hotel(hotel)
                .room(room)
                .roomCount(bookingRequest.getRoomsCount())
                .checkInDate(bookingRequest.getCheckInDate())
                .checkOutDate(bookingRequest.getCheckOutDate())
                .user(getCurrentUser())
                .amount(BigDecimal.TEN)
                .build();
        booking = bookingRepository.save(booking);
        return modelMapper.map(booking, BookingDto.class);
    }

    @Override
    @Transactional
    public BookingDto addGuest (List<GuestDto> guestDtoList, Long bookingId){
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(
                () -> new ResourceNotFoundException("Booking is not available with id"+ bookingId)
        );

        if(hasExpired(booking)){
            booking.setStatus(BookingStatus.Expired);
            bookingRepository.save(booking);
            throw new IllegalStateException("Booking is expired");
        }
        if(booking.getStatus() != BookingStatus.Reserved){
            throw new IllegalStateException("Booking is not under Reserved state, can not add guests");
        }

        for(GuestDto guestDto: guestDtoList){
            Guest guest = modelMapper.map(guestDto , Guest.class);
            guest.setUser(getCurrentUser());
            guestRepository.save(guest);
            booking.getGuests().add(guest);

        }

        booking.setStatus(BookingStatus.GuestsAdded);
        bookingRepository.save(booking);

        return modelMapper.map(booking , BookingDto.class);


    }

    public boolean hasExpired(Booking booking){
        return booking.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
    }

    public User getCurrentUser(){
        User user = new User();
        user.setId(1L);
//        TODO: REMOVE DUMMY USER
        return user;
    }
}

