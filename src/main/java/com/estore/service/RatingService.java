package com.estore.service;

import java.util.List;

import com.estore.request.CreateRatingRequest;
import com.estore.request.UpdateRatingRequest;
import com.estore.response.RatingResponse;

public interface RatingService {

    /**
     * Create Rating
     */
    RatingResponse createRating(CreateRatingRequest request);

    /**
     * Get All Ratings
     */
    List<RatingResponse> getAllRatings();

    /**
     * Get Rating By Id
     */
    RatingResponse getRatingById(Long id);

    /**
     * Update Rating
     */
    RatingResponse updateRating(Long id,
                                UpdateRatingRequest request);

    /**
     * Delete Rating
     */
    void deleteRating(Long id);

    /**
     * Get Ratings Of Product
     */
    List<RatingResponse> getRatingsByProduct(Long productId);

    /**
     * Get Ratings Given By User
     */
    List<RatingResponse> getRatingsByUser(Long userId);

}