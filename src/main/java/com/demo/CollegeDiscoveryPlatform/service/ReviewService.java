package com.demo.CollegeDiscoveryPlatform.service;
import org.springframework.stereotype.Service;

import com.demo.CollegeDiscoveryPlatform.dto.ReviewRequest;
import com.demo.CollegeDiscoveryPlatform.dto.ReviewResponse;
import com.demo.CollegeDiscoveryPlatform.exceptions.CollegeNotFoundException;
import com.demo.CollegeDiscoveryPlatform.model.College;
import com.demo.CollegeDiscoveryPlatform.model.Review;
import com.demo.CollegeDiscoveryPlatform.model.User;
import com.demo.CollegeDiscoveryPlatform.repository.CollegeRepository;
import com.demo.CollegeDiscoveryPlatform.repository.ReviewRepository;
import com.demo.CollegeDiscoveryPlatform.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final CollegeRepository collegeRepository;
    private final UserRepository userRepository;

    public ReviewResponse createReview(ReviewRequest request, Long userId) {

        College college = collegeRepository.findById(request.getCollegeId())
                .orElseThrow(() ->
                        new CollegeNotFoundException(
                                "College not found with id: " + request.getCollegeId()));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Review review = new Review();
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setCollege(college);
        review.setUser(user);

        return toResponse(reviewRepository.save(review));
    }

    private ReviewResponse toResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .collegeId(review.getCollege().getId())
                .userId(review.getUser().getId())
                .build();
    }
}
