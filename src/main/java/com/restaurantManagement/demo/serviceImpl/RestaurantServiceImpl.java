package com.restaurantManagement.demo.serviceImpl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.restaurantManagement.demo.entity.Restaurant;
import com.restaurantManagement.demo.exception.ResourceNotFoundException;
import com.restaurantManagement.demo.repository.RestaurantRepository;
import com.restaurantManagement.demo.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {

   private final RestaurantRepository restaurantRepository;

   public RestaurantServiceImpl(RestaurantRepository restaurantRepository)
   {
     this.restaurantRepository = restaurantRepository;

   }

   @Override
   public Restaurant createRestaurant(Restaurant restaurantDto) {

    Optional<Restaurant> existingRestaurant = restaurantRepository
            .findByNameAndAddress(restaurantDto.getName(), restaurantDto.getAddress());

    if (existingRestaurant.isPresent()) {
        throw new IllegalArgumentException("Restaurant already exists with the same name and address");
    }

    Restaurant restaurant = new Restaurant();
    restaurant.setName(restaurantDto.getName());
    restaurant.setCuisineType(restaurantDto.getCuisineType());
    restaurant.setAddress(restaurantDto.getAddress());
    restaurant.setPriceRange(restaurantDto.getPriceRange());

    return restaurantRepository.save(restaurant);
}


   @Override
    public Page<Restaurant> getAllRestaurants(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return restaurantRepository.findAll(pageable);
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Restaurant not found with id: " + id));
    }

}
