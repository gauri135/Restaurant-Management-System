package com.restaurantManagement.demo.serviceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.restaurantManagement.demo.dto.RestaurantRatingDto;
import com.restaurantManagement.demo.entity.Restaurant;
import com.restaurantManagement.demo.entity.Review;
import com.restaurantManagement.demo.enums.ReviewStatus;
import com.restaurantManagement.demo.exception.ResourceNotFoundException;
import com.restaurantManagement.demo.repository.RestaurantRepository;
import com.restaurantManagement.demo.repository.ReviewRepository;
import com.restaurantManagement.demo.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final RestaurantRepository restaurantRepository;

    private final ReviewRepository  reviewRepository;

    public ReviewServiceImpl(RestaurantRepository restaurantRepository,
        ReviewRepository  reviewRepository
    )
    {
        this.restaurantRepository = restaurantRepository;
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review addReview(Long restaurantId, Review review) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + restaurantId));

        review.setRestaurant(restaurant);
        review.setStatus(ReviewStatus.PENDING); 
        review.setVisitDate(LocalDate.now());
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByRestaurant(Long restaurantId) {
        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + restaurantId));

        return reviewRepository.findByRestaurantId(restaurantId);
    }

    @Override
    public Double getAverageRating(Long restaurantId) {

    List<Review> reviews = reviewRepository.findByRestaurantId(restaurantId);

    if (reviews.isEmpty()) {
        throw new ResourceNotFoundException("No reviews found for restaurant id: " + restaurantId);
    }

    int sum = 0;
    int count = 0;

    for (Review review : reviews) {
        if (review.getStatus() == ReviewStatus.APPROVED) {
            sum += review.getRating();
            count++;
        }
    }

    if (count == 0) {
        return 0.0;
    }

    return (double) sum / count;
    }


    @Override
    public List<RestaurantRatingDto> getTop3RestaurantsByCuisine(String cuisineType) {

    List<Restaurant> restaurants = restaurantRepository.findByCuisineType(cuisineType);

    if (restaurants.isEmpty()) {
        throw new ResourceNotFoundException("No restaurants found for cuisine type: " + cuisineType);
    }

    List<RestaurantRatingDto> ratingList = new ArrayList<>();

    for (Restaurant restaurant : restaurants) {
        List<Review> reviews = reviewRepository.findByRestaurantId(restaurant.getId());

        int sum = 0;
        int count = 0;

        for (Review review : reviews) {
            if (review.getStatus() == ReviewStatus.APPROVED) {
                sum = sum + review.getRating();
                count++;
            }
        }

        double averageRating = 0.0;
        if (count > 0) {
            averageRating = (double) sum / count;
        }

        ratingList.add(new RestaurantRatingDto(restaurant.getName(), averageRating));
    }

    for (int i = 0; i < ratingList.size(); i++) {
        for (int j = i + 1; j < ratingList.size(); j++) {
            if (ratingList.get(j).getAverageRating() > ratingList.get(i).getAverageRating()) {
                RestaurantRatingDto temp = ratingList.get(i);
                ratingList.set(i, ratingList.get(j));
                ratingList.set(j, temp);
            }
        }
    }

    List<RestaurantRatingDto> top3 = new ArrayList<>();
    for (int i = 0; i < ratingList.size() && i < 3; i++) {
        top3.add(ratingList.get(i));
    }

    return top3;
    }





}
