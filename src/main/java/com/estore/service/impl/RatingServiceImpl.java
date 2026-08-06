package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Product;
import com.estore.entity.Rating;
import com.estore.entity.User;
import com.estore.exception.ResourceNotFoundException;
import com.estore.mapper.RatingMapper;
import com.estore.repository.ProductRepository;
import com.estore.repository.RatingRepository;
import com.estore.repository.UserRepository;
import com.estore.request.CreateRatingRequest;
import com.estore.request.UpdateRatingRequest;
import com.estore.response.RatingResponse;
import com.estore.service.RatingService;

@Service
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final RatingMapper ratingMapper;

    public RatingServiceImpl(RatingRepository ratingRepository,
                             ProductRepository productRepository,
                             UserRepository userRepository,
                             RatingMapper ratingMapper) {

        this.ratingRepository = ratingRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.ratingMapper = ratingMapper;
    }
    @Override
    public RatingResponse createRating(CreateRatingRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : "
                                        + request.getUserId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id : "
                                        + request.getProductId()));

        Rating rating = new Rating();

        rating.setUser(user);

        rating.setProduct(product);

        rating.setRating(request.getRating());

        rating.setCreatedAt(LocalDateTime.now());

        Rating savedRating = ratingRepository.save(rating);

        return ratingMapper.toResponse(savedRating);

    }    @Override
    public List<RatingResponse> getAllRatings() {

        return ratingRepository.findAll()
                .stream()
                .map(ratingMapper::toResponse)
                .toList();

    }    @Override
    public RatingResponse getRatingById(Long id) {

        Rating rating = ratingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rating not found with id : " + id));

        return ratingMapper.toResponse(rating);

    }@Override
    public RatingResponse updateRating(Long id,
            UpdateRatingRequest request) {

Rating rating = ratingRepository.findById(id)
.orElseThrow(() ->
new ResourceNotFoundException(
     "Rating not found with id : " + id));

rating.setRating(request.getRating());

Rating updatedRating = ratingRepository.save(rating);

return ratingMapper.toResponse(updatedRating);

}@Override
public void deleteRating(Long id) {

    Rating rating = ratingRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Rating not found with id : " + id));

    ratingRepository.delete(rating);

}@Override
public List<RatingResponse> getRatingsByProduct(Long productId) {

    Product product = productRepository.findById(productId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Product not found with id : " + productId));

    return ratingRepository.findByProduct_Id(product.getId())
            .stream()
            .map(ratingMapper::toResponse)
            .toList();

}@Override
public List<RatingResponse> getRatingsByUser(Long userId) {

    User user = userRepository.findById(userId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "User not found with id : " + userId));

    return ratingRepository.findByUser_Id(user.getId())
            .stream()
            .map(ratingMapper::toResponse)
            .toList();

}
}