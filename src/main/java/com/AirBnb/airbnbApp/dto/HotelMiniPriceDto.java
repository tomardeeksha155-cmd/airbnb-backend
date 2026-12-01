package com.AirBnb.airbnbApp.dto;


import com.AirBnb.airbnbApp.entity.Hotel;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
public class HotelMiniPriceDto {
    private Hotel hotel;

    private BigDecimal price;


}
