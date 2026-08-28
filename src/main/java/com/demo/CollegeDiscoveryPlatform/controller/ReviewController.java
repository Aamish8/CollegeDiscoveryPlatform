package com.demo.CollegeDiscoveryPlatform.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CollegeDiscoveryPlatform.dto.ReviewRequest;
import com.demo.CollegeDiscoveryPlatform.dto.ReviewResponse;
import com.demo.CollegeDiscoveryPlatform.service.ReviewService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class ReviewController {
	private final ReviewService reviewService;
	@PostMapping
	public ReviewResponse create(@Valid @RequestBody ReviewRequest request,
	        @RequestParam Long userId) {

	    return reviewService.createReview(request, userId);
	}
}
