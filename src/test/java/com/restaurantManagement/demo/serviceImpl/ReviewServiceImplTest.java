package com.restaurantManagement.demo.serviceImpl;

import com.restaurantManagement.demo.dto.RestaurantRatingDto;
import com.restaurantManagement.demo.entity.Restaurant;
import com.restaurantManagement.demo.entity.Review;
import com.restaurantManagement.demo.enums.ReviewStatus;
import com.restaurantManagement.demo.exception.ResourceNotFoundException;
import com.restaurantManagement.demo.repository.RestaurantRepository;
import com.restaurantManagement.demo.repository.ReviewRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ReviewServiceImplTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ReviewServiceImpl reviewService;

    private Restaurant restaurant;
    private Review review;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        restaurant = new Restaurant();
        restaurant.setId(1L);
        restaurant.setName("Test Restaurant");
        restaurant.setCuisineType("Indian");

        review = new Review();
        review.setId(1L);
        review.setRating(5);
        review.setStatus(ReviewStatus.APPROVED);
    }

    @Test
     void testAddReview_Success() {
    Review review = new Review(); 
    review.setRating(4);

    when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));
    when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Review result = reviewService.addReview(1L, review);

    assertNotNull(result);
    assertEquals(ReviewStatus.PENDING, result.getStatus());
    assertEquals(LocalDate.now(), result.getVisitDate());
    verify(reviewRepository, times(1)).save(any(Review.class));
}

    @Test
    void testAddReview_RestaurantNotFound() {
        when(restaurantRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> reviewService.addReview(1L, review));
    }

    @Test
    void testGetReviewsByRestaurant_Success() {
        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));
        when(reviewRepository.findByRestaurantId(1L)).thenReturn(List.of(review));

        List<Review> reviews = reviewService.getReviewsByRestaurant(1L);

        assertNotNull(reviews);
        assertEquals(1, reviews.size());
    }

    @Test
    void testGetReviewsByRestaurant_NotFound() {
        when(restaurantRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> reviewService.getReviewsByRestaurant(1L));
    }

    @Test
    void testGetAverageRating_Success() {
        review.setStatus(ReviewStatus.APPROVED);
        when(reviewRepository.findByRestaurantId(1L)).thenReturn(List.of(review));

        Double avgRating = reviewService.getAverageRating(1L);

        assertEquals(5.0, avgRating);
    }

    @Test
    void testGetAverageRating_NoReviews() {
        when(reviewRepository.findByRestaurantId(1L)).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class,
                () -> reviewService.getAverageRating(1L));
    }

    @Test
    void testGetTop3RestaurantsByCuisine_Success() {
        Restaurant rest2 = new Restaurant();
        rest2.setId(2L);
        rest2.setName("Rest 2");
        rest2.setCuisineType("Indian");

        Restaurant rest3 = new Restaurant();
        rest3.setId(3L);
        rest3.setName("Rest 3");
        rest3.setCuisineType("Indian");

        when(restaurantRepository.findByCuisineType("Indian"))
                .thenReturn(List.of(restaurant, rest2, rest3));

        Review review2 = new Review();
        review2.setRating(4);
        review2.setStatus(ReviewStatus.APPROVED);

        Review review3 = new Review();
        review3.setRating(3);
        review3.setStatus(ReviewStatus.APPROVED);

        when(reviewRepository.findByRestaurantId(1L)).thenReturn(List.of(review));
        when(reviewRepository.findByRestaurantId(2L)).thenReturn(List.of(review2));
        when(reviewRepository.findByRestaurantId(3L)).thenReturn(List.of(review3));

        List<RestaurantRatingDto> top3 = reviewService.getTop3RestaurantsByCuisine("Indian");

        assertEquals(3, top3.size());
        assertEquals("Test Restaurant", top3.get(0).getRestaurantName());
    }

    @Test
    void testGetTop3RestaurantsByCuisine_NoRestaurantFound() {
        when(restaurantRepository.findByCuisineType("Mexican")).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class,
                () -> reviewService.getTop3RestaurantsByCuisine("Mexican"));
    }
}

