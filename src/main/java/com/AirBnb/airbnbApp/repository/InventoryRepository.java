package com.AirBnb.airbnbApp.repository;

import com.AirBnb.airbnbApp.entity.Booking;
import com.AirBnb.airbnbApp.entity.Hotel;
import com.AirBnb.airbnbApp.entity.Inventory;
import com.AirBnb.airbnbApp.entity.Room;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    void deleteByRoom( Room room);
    List<Inventory> findByHotelAndDateBetween(Hotel hotel, LocalDate startDate , LocalDate endDate );


    @Query("""
        Select DISTINCT i.hotel
        From Inventory i
        WHERE i.city = :city
            AND i.date BETWEEN :checkInDate AND :checkOutDate
            AND(i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
            AND i.closed = false
        GROUP BY i.hotel , i.room
        HAVING COUNT(i.date) = :dateCount
        """)
    Page<Hotel> findHotelsWithAvailability(
            @Param("city") String city,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            @Param("roomsCount")  Integer roomsCount,
            @Param("dateCount") Long dateCount,
            Pageable pageable );

    @Query("""
    SELECT i
    From Inventory i
        WHERE i.room.id = :room
            AND i.city = :city
            AND i.date BETWEEN :checkInDate AND :checkOutDate
            AND(i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
            AND i.closed = false
    """)
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Inventory> initiateBooking(@Param("city") String city,
                                    @Param("roomId") Long roomId,
                                    @Param("checkInDate") LocalDate checkInDate,
                                    @Param("checkOutDate") LocalDate checkOutDate,
                                    @Param("roomsCount")  Integer roomsCount);

}
