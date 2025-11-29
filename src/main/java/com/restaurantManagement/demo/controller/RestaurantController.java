package com.restaurantManagement.demo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restaurantManagement.demo.entity.Restaurant;
import com.restaurantManagement.demo.entity.Review;
import com.restaurantManagement.demo.service.RestaurantService;
import com.restaurantManagement.demo.service.ReviewService;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Restaurant Review APIs", description = "Handles Restaurants, Reviews and Analytics")
@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final ReviewService reviewService;

    public RestaurantController(RestaurantService restaurantService,
                                ReviewService reviewService) {
        this.restaurantService = restaurantService;
        this.reviewService = reviewService;
    }

    @Operation(summary = "Create a new restaurant")
    @PostMapping("/restaurants")
    public ResponseEntity<Restaurant> createRestaurant(@Valid @RequestBody Restaurant restaurant) {
    return ResponseEntity.status(HttpStatus.CREATED).body(restaurantService.createRestaurant(restaurant));
    }

    @Operation(summary = "Get all restaurants with pagination")
    @GetMapping("/restaurants")
    public ResponseEntity<Page<Restaurant>> getAllRestaurants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(restaurantService.getAllRestaurants(page, size));
    }

    @Operation(summary = "Get restaurant by ID")
    @GetMapping("/restaurants/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getRestaurantById(id));
    }

    @Operation(summary = "Add review to restaurant")
    @PostMapping("/restaurants/{id}/reviews")
    public ResponseEntity<Review> addReview(
            @PathVariable Long id,
            @Valid @RequestBody Review review) {
        return ResponseEntity.ok(reviewService.addReview(id, review));
    }

    @Operation(summary = "View all reviews for a restaurant")
    @GetMapping("/restaurants/{id}/reviews")
    public ResponseEntity<List<Review>> getReviewsByRestaurant(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByRestaurant(id));
    }





}
