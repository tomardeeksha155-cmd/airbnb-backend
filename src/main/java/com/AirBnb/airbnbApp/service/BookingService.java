package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.dto.BookingDto;
import com.AirBnb.airbnbApp.dto.BookingRequestDto;
import com.AirBnb.airbnbApp.dto.GuestDto;


import java.util.List;


public interface BookingService {
    BookingDto initiateBooking(BookingRequestDto bookingRequest);

    BookingDto addGuest (List<GuestDto> guestDtoList, Long bookingId);
}
