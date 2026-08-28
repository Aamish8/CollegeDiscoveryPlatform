package com.demo.CollegeDiscoveryPlatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.CollegeDiscoveryPlatform.dto.PlacementRequest;
import com.demo.CollegeDiscoveryPlatform.dto.PlacementResponse;
import com.demo.CollegeDiscoveryPlatform.exceptions.CollegeNotFoundException;
import com.demo.CollegeDiscoveryPlatform.exceptions.PlacementNotFoundException;
import com.demo.CollegeDiscoveryPlatform.model.College;
import com.demo.CollegeDiscoveryPlatform.model.Placement;
import com.demo.CollegeDiscoveryPlatform.repository.CollegeRepository;
import com.demo.CollegeDiscoveryPlatform.repository.PlacementRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlacementService {

    private final PlacementRepository placementRepository;
    private final CollegeRepository collegeRepository;

    public PlacementResponse createPlacement(PlacementRequest request) {

        College college = collegeRepository.findById(request.getCollegeId())
                .orElseThrow(() ->
                        new CollegeNotFoundException(
                                "College not found with id: " + request.getCollegeId()));

        Placement placement = new Placement();
        placement.setAveragePackage(request.getAveragePackage());
        placement.setHighestPackage(request.getHighestPackage());
        placement.setPlacementPercentage(request.getPlacementPercentage());
        placement.setCollege(college);

        return toResponse(placementRepository.save(placement));
    }

    public List<PlacementResponse> getAllPlacements() {
        return placementRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public PlacementResponse getPlacementById(Long id) {
        Placement placement = placementRepository.findById(id)
                .orElseThrow(() ->
                        new PlacementNotFoundException(
                                "Placement not found with id: " + id));

        return toResponse(placement);
    }

    private PlacementResponse toResponse(Placement placement) {
        return PlacementResponse.builder()
                .id(placement.getId())
                .averagePackage(placement.getAveragePackage())
                .highestPackage(placement.getHighestPackage())
                .placementPercentage(placement.getPlacementPercentage())
                .collegeId(placement.getCollege().getId())
                .build();
    }
}