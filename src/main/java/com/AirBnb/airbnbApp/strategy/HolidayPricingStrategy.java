package com.AirBnb.airbnbApp.strategy;

import com.AirBnb.airbnbApp.entity.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
@RequiredArgsConstructor
public class HolidayPricingStrategy implements PricingStrategy{
    private final PricingStrategy wrapped;
    @Override
    public BigDecimal calculatePrice(Inventory inventory)
    {
        BigDecimal price = wrapped.calculatePrice(inventory);
        boolean isTodayHoliday = true;
//        TODO: CREATE AN ARRAY OR CALL AN API TO FIND OUT HOLIDAY

        if(isTodayHoliday){
            price = price.multiply(BigDecimal.valueOf(1.5));
            return price;
        }

        return price;
    }
}
