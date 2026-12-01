package com.AirBnb.airbnbApp.repository;

import com.AirBnb.airbnbApp.dto.HotelMiniPriceDto;
import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.HotelMiniPrice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface HotelMinPriceRepository extends JpaRepository<HotelMiniPrice , Long> {
    Optional<HotelMiniPrice> findByHotelAndDate(Hotel hotel , LocalDate date);

    @Query("""
        Select new com.AirBnb.airbnbApp.dto.HotelMiniPriceDto(i.hotel , AVG(i.price))
        From HotelMinPrice i
        WHERE i.hotel.city = :city
            AND i.date BETWEEN :checkInDate AND :checkOutDate
            AND i.hotel.active = true
        GROUP BY i.hotel
        """)
    Page<HotelMiniPriceDto> findHotels(
            @Param("city") String city,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            Pageable pageable );
}
