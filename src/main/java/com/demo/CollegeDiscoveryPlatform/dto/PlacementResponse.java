package com.demo.CollegeDiscoveryPlatform.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PlacementResponse {

    private Long id;
    private Double averagePackage;
    private Double highestPackage;
    private Integer placementPercentage;
    private Long collegeId;
}