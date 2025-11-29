package com.restaurantManagement.demo.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import com.restaurantManagement.demo.entity.Restaurant;
import com.restaurantManagement.demo.enums.PriceRange;
import com.restaurantManagement.demo.exception.ResourceNotFoundException;
import com.restaurantManagement.demo.repository.RestaurantRepository;

public class RestaurantServiceImplTest {

     @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantServiceImpl restaurantService;

    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        restaurant = new Restaurant();
        restaurant.setId(1L);
        restaurant.setName("Test Restaurant");
        restaurant.setAddress("Mumbai");
        restaurant.setCuisineType("INDIAN");
        restaurant.setPriceRange(PriceRange.HIGH);
    }

    @Test
    void testCreateRestaurant_Success() {
        when(restaurantRepository.findByNameAndAddress("Test Restaurant", "Mumbai"))
                .thenReturn(Optional.empty());
        when(restaurantRepository.save(any(Restaurant.class)))
                .thenReturn(restaurant);

        Restaurant result = restaurantService.createRestaurant(restaurant);

        assertNotNull(result);
        assertEquals("Test Restaurant", result.getName());
        verify(restaurantRepository, times(1)).save(any(Restaurant.class));
    }

    @Test
    void testCreateRestaurant_AlreadyExists() {
        when(restaurantRepository.findByNameAndAddress("Test Restaurant", "Mumbai"))
                .thenReturn(Optional.of(restaurant));

        assertThrows(IllegalArgumentException.class, () -> restaurantService.createRestaurant(restaurant));
    }

    @Test
    void testGetRestaurantById_Success() {
        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));

        Restaurant result = restaurantService.getRestaurantById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetRestaurantById_NotFound() {
        when(restaurantRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> restaurantService.getRestaurantById(1L));
    }

    @Test
    void testGetAllRestaurants() {
        Page<Restaurant> page = new PageImpl<>(List.of(restaurant));
        when(restaurantRepository.findAll(PageRequest.of(0, 10))).thenReturn(page);

        Page<Restaurant> result = restaurantService.getAllRestaurants(0, 10);

        assertEquals(1, result.getTotalElements());
    }

}
