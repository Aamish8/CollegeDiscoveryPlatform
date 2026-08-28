package com.demo.CollegeDiscoveryPlatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CollegeDiscoveryPlatform.dto.PlacementRequest;
import com.demo.CollegeDiscoveryPlatform.dto.PlacementResponse;
import com.demo.CollegeDiscoveryPlatform.service.PlacementService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/placements")
@RequiredArgsConstructor
public class PlacementController {

    private final PlacementService placementService;

    @PostMapping
    public PlacementResponse create(
            @Valid @RequestBody PlacementRequest request) {

        return placementService.createPlacement(request);
    }

    @GetMapping
    public List<PlacementResponse> getAll() {
        return placementService.getAllPlacements();
    }

    @GetMapping("/{id}")
    public PlacementResponse getById(@PathVariable Long id) {
        return placementService.getPlacementById(id);
    }
}
