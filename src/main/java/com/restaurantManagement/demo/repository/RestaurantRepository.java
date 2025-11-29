package com.restaurantManagement.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurantManagement.demo.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>{

    Optional<Restaurant> findByNameAndAddress(String name, String address);

    List<Restaurant> findByCuisineType(String cuisineType);


}
