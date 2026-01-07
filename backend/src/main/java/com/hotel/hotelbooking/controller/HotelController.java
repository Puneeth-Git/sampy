package com.hotel.hotelbooking.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hotel.hotelbooking.entity.Hotel;
import com.hotel.hotelbooking.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @GetMapping("/{hotelId}/timings")
    public Map<String, String> getHotelTimings(@PathVariable Long hotelId) {

        Hotel hotel = hotelService.getHotelById(hotelId);

        Map<String, String> response = new HashMap<>();
        response.put("checkInTime", hotel.getCheckInTime());
        response.put("checkOutTime", hotel.getCheckOutTime());

        return response;
    }
}