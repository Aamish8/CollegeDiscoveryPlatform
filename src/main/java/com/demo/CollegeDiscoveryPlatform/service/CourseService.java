package com.demo.CollegeDiscoveryPlatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.CollegeDiscoveryPlatform.dto.CourseRequest;
import com.demo.CollegeDiscoveryPlatform.dto.CourseResponse;
import com.demo.CollegeDiscoveryPlatform.exceptions.CollegeNotFoundException;
import com.demo.CollegeDiscoveryPlatform.exceptions.CourseNotFoundException;
import com.demo.CollegeDiscoveryPlatform.model.College;
import com.demo.CollegeDiscoveryPlatform.model.Course;
import com.demo.CollegeDiscoveryPlatform.repository.CollegeRepository;
import com.demo.CollegeDiscoveryPlatform.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {
 private final CourseRepository courseRepo;
 private final CollegeRepository collegeRepo;
 public CourseResponse createCourse(CourseRequest request) {
	 College college=collegeRepo.findById(request.getCollegeId()).
			 orElseThrow(()->new CollegeNotFoundException("College does not exists with id: "+request.getCollegeId()));
	 Course course=new Course();
	 course.setCollege(college);
	 course.setFees(request.getFees());
	 course.setName(request.getName());
	 Course saved=courseRepo.save(course);
	 return toResponse(saved);
 }
 public CourseResponse toResponse(Course course) {
	 return CourseResponse.builder()
			 .id(course.getId())
			 .collegeId(course.getId())
			 .fees(course.getFees())
			 .name(course.getName())
			 .build();
 }
 public List<CourseResponse> getAllCourses(){
	 return courseRepo.findAll()
			 .stream()
			 .map(this::toResponse)
			 .toList();
 }
 public CourseResponse getCourseById(Long id) {
	    Course course = courseRepo.findById(id)
	            .orElseThrow(() ->
	                    new CourseNotFoundException("Course not found with id: " + id));

	    return toResponse(course);
	}
}
