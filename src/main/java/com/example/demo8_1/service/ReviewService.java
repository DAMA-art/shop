package com.example.demo8_1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo8_1.dto.ReviewDto;
import com.example.demo8_1.model.Product;
import com.example.demo8_1.model.Review;
import com.example.demo8_1.model.User;
import com.example.demo8_1.repository.ReviewRepository;

@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private ProductService productService;
    
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }
    
    public Optional<Review> findById(Long id) {
        return reviewRepository.findById(id);
    }
    
    public List<Review> findByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }
    
    public List<Review> findByUserId(Long userId) {
        return reviewRepository.findByUserId(userId);
    }
    
    public Review save(Review review) {
        return reviewRepository.save(review);
    }
    
    public void deleteById(Long id) {
        reviewRepository.deleteById(id);
    }
    
    public Review createReview(ReviewDto reviewDto, User user) {
        Product product = productService.findById(reviewDto.getProductId())
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());
        
        return reviewRepository.save(review);
    }
    
    public Double getAverageRatingForProduct(Long productId) {
        return reviewRepository.findAverageRatingByProductId(productId);
    }
}