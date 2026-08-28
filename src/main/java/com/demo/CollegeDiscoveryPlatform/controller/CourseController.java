package com.demo.CollegeDiscoveryPlatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CollegeDiscoveryPlatform.dto.CourseRequest;
import com.demo.CollegeDiscoveryPlatform.dto.CourseResponse;
import com.demo.CollegeDiscoveryPlatform.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course")
public class CourseController {
  private final CourseService courseService;
  @PostMapping
  public CourseResponse createCourse(@Valid @RequestBody CourseRequest request) {
	  return courseService.createCourse(request);
  }
  @GetMapping
  public List<CourseResponse> getAll() {
      return courseService.getAllCourses();
  }

  @GetMapping("/{id}")
  public CourseResponse getById(@PathVariable Long id) {
      return courseService.getCourseById(id);
  }
}
