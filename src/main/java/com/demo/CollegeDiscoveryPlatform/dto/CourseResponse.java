package com.demo.CollegeDiscoveryPlatform.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseResponse {

    private Long id;
    private String name;
    private Double fees;
    private Long collegeId;
}