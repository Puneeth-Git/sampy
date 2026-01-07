package com.hotel.hotelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hotel.hotelbooking.entity.Review;
import com.hotel.hotelbooking.service.ReviewService;

@RestController
@RequestMapping("/api/hotels")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/{hotelId}/reviews")
    public List<Review> getReviews(@PathVariable Long hotelId) {
        return reviewService.getReviews(hotelId);
    }
}