package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.HotelMiniPrice;
import com.AirBnb.airbnbApp.entity.Inventory;
import com.AirBnb.airbnbApp.exception.ResourceNotFoundException;
import com.AirBnb.airbnbApp.repository.HotelMinPriceRepository;
import com.AirBnb.airbnbApp.repository.HotelRepository;
import com.AirBnb.airbnbApp.repository.InventoryRepository;
import com.AirBnb.airbnbApp.strategy.PricingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PricingUpdateService {
    private final HotelRepository hotelRepository;
    private final InventoryRepository inventoryRepository;
    private final PricingService pricingService;
    private final HotelMinPriceRepository hotelMinPriceRepository;

    public void updatePrice(){
        int pageNumber = 0;
        int  batchSize = 100;
        while(true){

            Pageable pageable = PageRequest.of(pageNumber, batchSize);
            Page<Hotel> hotelPage = hotelRepository.findAll(pageable);
            if(hotelPage.isEmpty()){
                break;
            }
            for(Hotel hotel: hotelPage.getContent()){
                updateHotelPrice(hotel);
            }
           pageNumber++;
        }

    }

    private void updateHotelPrice(Hotel hotel){
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusYears(1);
        List<Inventory> inventoryList = inventoryRepository.findByHotelAndDateBetween(hotel,startDate , endDate );

        for(Inventory inventory: inventoryList){
            BigDecimal dynamicPrice = pricingService.calculateDynamicPricing(inventory);
            inventory.setPrice(dynamicPrice);
        }
        inventoryRepository.saveAll(inventoryList);
        updateHotelMinPrice(inventoryList, hotel);
    }

    private void updateHotelMinPrice(List<Inventory> inventoryList, Hotel hotel){
        Map<LocalDate, BigDecimal> minPrice = new HashMap<>();

        for(Inventory inventory: inventoryList){
            minPrice.merge(inventory.getDate(), inventory.getPrice(),BigDecimal::min);
        }

        List<HotelMiniPrice> hotelMiniPriceList = new ArrayList<>();


        minPrice.forEach((date,price)->{
            HotelMiniPrice hotelMiniPrice = hotelMinPriceRepository.findByHotelAndDate(hotel,date).orElse(
                    new HotelMiniPrice(date, hotel)
            );
            hotelMiniPrice.setPrice(price);
            hotelMiniPriceList.add(hotelMiniPrice);

        });
        hotelMinPriceRepository.saveAll(hotelMiniPriceList);


    }
}
