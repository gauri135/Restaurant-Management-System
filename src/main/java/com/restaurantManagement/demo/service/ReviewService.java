package com.restaurantManagement.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.restaurantManagement.demo.dto.RestaurantRatingDto;
import com.restaurantManagement.demo.entity.Review;

@Service
public interface ReviewService {

    Review addReview(Long restaurantId, Review review);
    List<Review> getReviewsByRestaurant(Long restaurantId);
    Double getAverageRating(Long restaurantId);
    List<RestaurantRatingDto> getTop3RestaurantsByCuisine(String cuisineType);

}
