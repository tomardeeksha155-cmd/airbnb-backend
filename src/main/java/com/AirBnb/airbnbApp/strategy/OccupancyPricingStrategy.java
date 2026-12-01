package com.AirBnb.airbnbApp.strategy;

import com.AirBnb.airbnbApp.entity.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
@RequiredArgsConstructor
public class OccupancyPricingStrategy implements PricingStrategy{
    private final PricingStrategy wrapped;
    @Override
    public BigDecimal calculatePrice(Inventory inventory)
    {
        BigDecimal price = wrapped.calculatePrice(inventory);
        double occupancyRate = (double) inventory.getBookedCount()/ inventory.getTotalCount();
        if(occupancyRate > 0.8){
            return price.multiply(BigDecimal.valueOf(1.15));
        }
        return price;
    }
}
