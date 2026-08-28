package com.demo.CollegeDiscoveryPlatform.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.demo.CollegeDiscoveryPlatform.model.College;
@Repository
public interface CollegeRepository
				extends JpaRepository<College, Long>,JpaSpecificationExecutor<College> {
	
}