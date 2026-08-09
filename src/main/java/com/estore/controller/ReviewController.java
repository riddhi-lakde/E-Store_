package com.estore.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.estore.request.CreateReviewRequest;
import com.estore.request.UpdateReviewRequest;
import com.estore.response.ReviewResponse;
import com.estore.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    /**
     * Create Review
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(
            @Valid @RequestBody CreateReviewRequest request) {

        ReviewResponse response =
                reviewService.createReview(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get All Reviews
     */
    @GetMapping
    public ResponseEntity<List<ReviewResponse>> getAllReviews() {

        List<ReviewResponse> response =
                reviewService.getAllReviews();

        return ResponseEntity.ok(response);
    }

    /**
     * Get Review By Id
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> getReviewById(
            @PathVariable Long id) {

        ReviewResponse response =
                reviewService.getReviewById(id);

        return ResponseEntity.ok(response);
    }

    /**
     * Update Review
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody UpdateReviewRequest request) {

        ReviewResponse response =
                reviewService.updateReview(id, request);

        return ResponseEntity.ok(response);
    }

    /**
     * Delete Review
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(
            @PathVariable Long id) {

        reviewService.deleteReview(id);

        return ResponseEntity.ok("Review deleted successfully");
    }

    /**
     * Get Reviews By Product
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByProduct(
            @PathVariable Long productId) {

        List<ReviewResponse> response =
                reviewService.getReviewsByProduct(productId);

        return ResponseEntity.ok(response);
    }

    /**
     * Get Reviews By User
     */
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByUser(
            @PathVariable Long userId) {

        List<ReviewResponse> response =
                reviewService.getReviewsByUser(userId);

        return ResponseEntity.ok(response);
    }
}