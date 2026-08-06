package com.estore.mapper;

import org.springframework.stereotype.Component;

import com.estore.entity.Rating;
import com.estore.response.RatingResponse;

@Component
public class RatingMapper {

    public RatingResponse toResponse(Rating rating) {

        if (rating == null) {
            return null;
        }

        RatingResponse response = new RatingResponse();

        response.setRatingId(rating.getId());

        if (rating.getUser() != null) {

            response.setUserId(rating.getUser().getId());

            response.setUserName(
                    rating.getUser().getFirstName()
                    + " "
                    + rating.getUser().getLastName());

        }

        if (rating.getProduct() != null) {

            response.setProductId(rating.getProduct().getId());

            response.setProductName(
                    rating.getProduct().getTitle());

        }

        response.setRating(rating.getRating());

        response.setCreatedAt(rating.getCreatedAt());

        return response;
    }

}