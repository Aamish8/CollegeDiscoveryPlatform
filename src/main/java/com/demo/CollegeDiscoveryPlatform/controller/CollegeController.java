package com.demo.CollegeDiscoveryPlatform.controller;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CollegeDiscoveryPlatform.dto.CollegeRequest;
import com.demo.CollegeDiscoveryPlatform.dto.CollegeResponse;
import com.demo.CollegeDiscoveryPlatform.model.College;
import com.demo.CollegeDiscoveryPlatform.service.CollegeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/colleges")
@RequiredArgsConstructor
public class CollegeController {

    private final CollegeService collegeService;

    @PostMapping
    public CollegeResponse create(@Valid @RequestBody CollegeRequest college) {
        return collegeService.createCollege(college);
    }

    @GetMapping
    public List<CollegeResponse> getAll() {
        return collegeService.getAllColleges();
    }

    @GetMapping("/{id}")
    public CollegeResponse getById(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }

    @PutMapping("/{id}")
    public CollegeResponse update(
            @PathVariable Long id,
            @RequestBody College college) {
        return collegeService.updateCollege(id, college);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        collegeService.deleteCollege(id);
    }
    @GetMapping("/search")
    public Page<CollegeResponse> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double maxFees,
            @RequestParam(required = false) Double minRating,
            @PageableDefault(size = 10) Pageable pageable) {

        return collegeService.searchColleges(
                name, location, maxFees, minRating, pageable);
    }
}
