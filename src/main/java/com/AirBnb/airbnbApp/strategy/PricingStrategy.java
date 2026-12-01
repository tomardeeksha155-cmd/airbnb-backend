package com.AirBnb.airbnbApp.strategy;

import com.AirBnb.airbnbApp.entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculatePrice(Inventory inventory);
}
