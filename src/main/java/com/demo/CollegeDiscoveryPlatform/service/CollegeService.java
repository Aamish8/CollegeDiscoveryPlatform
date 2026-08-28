package com.demo.CollegeDiscoveryPlatform.service;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.demo.CollegeDiscoveryPlatform.dto.CollegeRequest;
import com.demo.CollegeDiscoveryPlatform.dto.CollegeResponse;
import com.demo.CollegeDiscoveryPlatform.exceptions.CollegeNotFoundException;
import com.demo.CollegeDiscoveryPlatform.model.College;
import com.demo.CollegeDiscoveryPlatform.repository.CollegeRepository;
import com.demo.CollegeDiscoveryPlatform.specification.CollegeSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CollegeService {

    private final CollegeRepository collegeRepository;

    public CollegeResponse createCollege(CollegeRequest college) {
    	College col=new College();
    	col.setFees(college.getFees());
    	col.setLocation(college.getLocation());
    	col.setName(college.getName());
    	col.setRating(college.getRating());
    	System.out.println(college.getName()+" "+college.getLocation()+" "+college.getFees()+" "+college.getRating());
        return toResponse(collegeRepository.save(col));
    }

    public List<CollegeResponse> getAllColleges() {
        return collegeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CollegeResponse getCollegeById(Long id) {
        return toResponse(
                collegeRepository.findById(id)
                        .orElseThrow(() -> new CollegeNotFoundException("College not found"))
        );
    }

    public CollegeResponse updateCollege(Long id, College college) {
        College existing = collegeRepository.findById(id)
                .orElseThrow(() -> new CollegeNotFoundException("College not found"));

        existing.setName(college.getName());
        existing.setLocation(college.getLocation());
        existing.setFees(college.getFees());
        existing.setRating(college.getRating());

        return toResponse(collegeRepository.save(existing));
    }

    public Page<CollegeResponse> searchColleges(
            String name,
            String location,
            Double maxFees,
            Double minRating,
            Pageable pageable) {

        Specification<College> specification =
                CollegeSpecification.filter(
                        name, location, maxFees, minRating);

        return collegeRepository.findAll(specification, pageable)
                .map(this::toResponse);
    }
    public void deleteCollege(Long id) {
        College college = collegeRepository.findById(id)
        		.orElseThrow(()->new CollegeNotFoundException("College Not Found"));
        collegeRepository.delete(college);
    }
    public CollegeResponse toResponse(College college) {
        return CollegeResponse.builder()
        		.id(college.getId())
        		.fees(college.getFees())
        		.location(college.getLocation())
        		.rating(college.getRating())
        		.name(college.getName())
        		.build();
    }
}
