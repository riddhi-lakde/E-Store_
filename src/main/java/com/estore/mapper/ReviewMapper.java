package com.estore.mapper;

import org.springframework.stereotype.Component;

import com.estore.entity.Review;
import com.estore.response.ReviewResponse;

@Component
public class ReviewMapper {

    public ReviewResponse toResponse(Review review) {

        if (review == null) {
            return null;
        }

        ReviewResponse response = new ReviewResponse();

        response.setReviewId(review.getId());

        if (review.getUser() != null) {

            response.setUserId(review.getUser().getId());

            response.setUserName(
                    review.getUser().getFirstName()
                    + " "
                    + review.getUser().getLastName());
        }

        if (review.getProduct() != null) {

            response.setProductId(review.getProduct().getId());

            response.setProductName(review.getProduct().getTitle());
        }

        response.setReview(review.getReview());

        response.setCreatedAt(review.getCreatedAt());

        return response;
    }
}