package com.hotel.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.hotelbooking.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
