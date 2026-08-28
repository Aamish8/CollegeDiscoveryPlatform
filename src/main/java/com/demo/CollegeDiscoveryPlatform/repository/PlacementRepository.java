package com.demo.CollegeDiscoveryPlatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.CollegeDiscoveryPlatform.model.Placement;

public interface PlacementRepository extends JpaRepository<Placement, Long> {
}
