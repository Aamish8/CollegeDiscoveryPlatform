package com.demo.CollegeDiscoveryPlatform.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CollegeResponse {

    private Long id;
    private String name;
    private String location;
    private Double fees;
    private Double rating;
}
