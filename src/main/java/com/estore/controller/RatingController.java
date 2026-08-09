package com.estore.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.estore.request.CreateRatingRequest;
import com.estore.request.UpdateRatingRequest;
import com.estore.response.RatingResponse;
import com.estore.service.RatingService;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    /**
     * Create Rating
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<RatingResponse> createRating(
            @Valid @RequestBody CreateRatingRequest request) {

        RatingResponse response =
                ratingService.createRating(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get All Ratings
     */
    @GetMapping
    public ResponseEntity<List<RatingResponse>> getAllRatings() {

        List<RatingResponse> response =
                ratingService.getAllRatings();

        return ResponseEntity.ok(response);
    }

    /**
     * Get Rating By Id
     */
    @GetMapping("/{id}")
    public ResponseEntity<RatingResponse> getRatingById(
            @PathVariable Long id) {

        RatingResponse response =
                ratingService.getRatingById(id);

        return ResponseEntity.ok(response);
    }

    /**
     * Update Rating
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @PutMapping("/{id}")
    public ResponseEntity<RatingResponse> updateRating(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRatingRequest request) {

        RatingResponse response =
                ratingService.updateRating(id, request);

        return ResponseEntity.ok(response);
    }

    /**
     * Delete Rating
     */
    @PreAuthorize("hasRole('CUSTOMER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRating(
            @PathVariable Long id) {

        ratingService.deleteRating(id);

        return ResponseEntity.ok("Rating deleted successfully");
    }

    /**
     * Get Ratings By Product
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<RatingResponse>> getRatingsByProduct(
            @PathVariable Long productId) {

        List<RatingResponse> response =
                ratingService.getRatingsByProduct(productId);

        return ResponseEntity.ok(response);
    }

    /**
     * Get Ratings By User
     */
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RatingResponse>> getRatingsByUser(
            @PathVariable Long userId) {

        List<RatingResponse> response =
                ratingService.getRatingsByUser(userId);

        return ResponseEntity.ok(response);
    }

}