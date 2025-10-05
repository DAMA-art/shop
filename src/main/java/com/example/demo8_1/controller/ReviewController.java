package com.example.demo8_1.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo8_1.dto.ReviewDto;
import com.example.demo8_1.model.Review;
import com.example.demo8_1.model.User;
import com.example.demo8_1.service.ReviewService;
import com.example.demo8_1.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/reviews")
public class ReviewController {
    
    @Autowired
    private ReviewService reviewService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/create")
    public String createReview(@Valid @ModelAttribute ReviewDto reviewDto, 
                             BindingResult result) {
        
        if (result.hasErrors()) {
            return "redirect:/products/" + reviewDto.getProductId() + "?error";
        }
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Optional<User> user = userService.findByUsername(username);
        
        if (user.isPresent()) {
            reviewService.createReview(reviewDto, user.get());
            return "redirect:/products/" + reviewDto.getProductId() + "?review_success";
        }
        
        return "redirect:/login";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteReview(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        Optional<Review> review = reviewService.findById(id);
        if (review.isPresent() && 
            (review.get().getUser().getUsername().equals(username) || 
             auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")))) {
            reviewService.deleteById(id);
        }
        
        return "redirect:/products/" + review.get().getProduct().getId();
    }
}