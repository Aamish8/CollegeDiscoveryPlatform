package com.demo.CollegeDiscoveryPlatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.CollegeDiscoveryPlatform.model.SavedCollege;

public interface SavedCollegeRepository extends JpaRepository<SavedCollege, Long> {
    List<SavedCollege> findByUserId(Long userId);
}
