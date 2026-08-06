package com.estore.service;

import java.util.List;

import com.estore.request.CreateReviewRequest;
import com.estore.request.UpdateReviewRequest;
import com.estore.response.ReviewResponse;

public interface ReviewService {

    ReviewResponse createReview(CreateReviewRequest request);

    List<ReviewResponse> getAllReviews();

    ReviewResponse getReviewById(Long id);

    ReviewResponse updateReview(Long id,
                                UpdateReviewRequest request);

    void deleteReview(Long id);

    List<ReviewResponse> getReviewsByProduct(Long productId);

    List<ReviewResponse> getReviewsByUser(Long userId);

}