package com.demo.CollegeDiscoveryPlatform.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class PlacementRequest {

    @NotNull
    private Double averagePackage;

    @NotNull
    private Double highestPackage;

    @NotNull
    @PositiveOrZero
    private Integer placementPercentage;

    @NotNull
    private Long collegeId;
}