package com.AirBnb.airbnbApp.controller;


import com.AirBnb.airbnbApp.dto.HotelDto;
import com.AirBnb.airbnbApp.dto.HotelMiniPriceDto;
import com.AirBnb.airbnbApp.dto.HotelSearchRequestDto;
import com.AirBnb.airbnbApp.service.HotelService;
import com.AirBnb.airbnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/hotels")
public class HotelBrowseController {

    private final InventoryService inventoryService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelMiniPriceDto>> searchHotels(@RequestBody HotelSearchRequestDto hotelSearchRequestDto){
        Page<HotelMiniPriceDto> page = inventoryService.searchHotels(hotelSearchRequestDto);
        return ResponseEntity.ok(page);
    }
//TODO

}
