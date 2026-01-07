package com.hotel.hotelbooking.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotel.hotelbooking.entity.Review;
import com.hotel.hotelbooking.repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public List<Review> getReviews(Long hotelId) {
        return reviewRepository.findByHotelId(hotelId);
    }
}
