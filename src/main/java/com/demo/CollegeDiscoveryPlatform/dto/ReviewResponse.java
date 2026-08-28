package com.demo.CollegeDiscoveryPlatform.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReviewResponse {

    private Long id;
    private Integer rating;
    private String comment;
    private Long collegeId;
    private Long userId;
}
