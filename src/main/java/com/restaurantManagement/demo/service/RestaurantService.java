package com.restaurantManagement.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.restaurantManagement.demo.entity.Restaurant;

@Service
public interface RestaurantService {

    Restaurant createRestaurant(Restaurant restaurant);
    Page<Restaurant> getAllRestaurants(int page, int size);
    Restaurant getRestaurantById(Long id);

}
