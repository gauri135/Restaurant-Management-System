package com.restaurantManagement.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RestaurantRatingDto {
    private String restaurantName;
    private Double averageRating;
}
