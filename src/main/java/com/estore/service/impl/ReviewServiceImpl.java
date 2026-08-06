package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Product;
import com.estore.entity.Review;
import com.estore.entity.User;
import com.estore.exception.ResourceNotFoundException;
import com.estore.mapper.ReviewMapper;
import com.estore.repository.ProductRepository;
import com.estore.repository.ReviewRepository;
import com.estore.repository.UserRepository;
import com.estore.request.CreateReviewRequest;
import com.estore.request.UpdateReviewRequest;
import com.estore.response.ReviewResponse;
import com.estore.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ReviewMapper reviewMapper;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             ProductRepository productRepository,
                             UserRepository userRepository,
                             ReviewMapper reviewMapper) {

        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.reviewMapper = reviewMapper;
    }

    @Override
    public ReviewResponse createReview(CreateReviewRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + request.getUserId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id : " + request.getProductId()));

        Review review = new Review();

        review.setUser(user);
        review.setProduct(product);
        review.setReview(request.getReview());
        review.setCreatedAt(LocalDateTime.now());

        Review savedReview = reviewRepository.save(review);

        return reviewMapper.toResponse(savedReview);
    }

    @Override
    public List<ReviewResponse> getAllReviews() {

        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }

    @Override
    public ReviewResponse getReviewById(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Review not found with id : " + id));

        return reviewMapper.toResponse(review);
    }    @Override
    public ReviewResponse updateReview(Long id,
            UpdateReviewRequest request) {

Review review = reviewRepository.findById(id)
.orElseThrow(() ->
new ResourceNotFoundException(
     "Review not found with id : " + id));

review.setReview(request.getReview());

Review updatedReview = reviewRepository.save(review);

return reviewMapper.toResponse(updatedReview);
}

@Override
public void deleteReview(Long id) {

Review review = reviewRepository.findById(id)
.orElseThrow(() ->
new ResourceNotFoundException(
     "Review not found with id : " + id));

reviewRepository.delete(review);
}

@Override
public List<ReviewResponse> getReviewsByProduct(Long productId) {

productRepository.findById(productId)
.orElseThrow(() ->
new ResourceNotFoundException(
     "Product not found with id : " + productId));

return reviewRepository.findByProduct_Id(productId)
.stream()
.map(reviewMapper::toResponse)
.toList();
}

@Override
public List<ReviewResponse> getReviewsByUser(Long userId) {

userRepository.findById(userId)
.orElseThrow(() ->
new ResourceNotFoundException(
     "User not found with id : " + userId));

return reviewRepository.findByUser_Id(userId)
.stream()
.map(reviewMapper::toResponse)
.toList();
}

}