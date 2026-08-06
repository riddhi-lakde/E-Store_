package com.estore.request;

import jakarta.validation.constraints.NotBlank;

public class UpdateReviewRequest {

    @NotBlank(message = "Review cannot be empty")
    private String review;

    public UpdateReviewRequest() {
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }
}