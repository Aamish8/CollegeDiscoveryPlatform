package com.demo.CollegeDiscoveryPlatform.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.CollegeDiscoveryPlatform.dto.ErrorResponse;

import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
   @ExceptionHandler(CollegeNotFoundException.class)
   public ResponseEntity<ErrorResponse> collegeNotFound(CollegeNotFoundException ex){
	   ErrorResponse error=ErrorResponse.builder()
			   				.message(ex.getMessage())
			   				.status(HttpStatus.NOT_FOUND.value())
			   				.occuredAt(LocalDateTime.now())
			   				.build();
	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
   }
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<ErrorResponse> handleValidation(
           MethodArgumentNotValidException ex) {

       String message = ex.getBindingResult()
               .getFieldErrors()
               .get(0)
               .getDefaultMessage();

       return ResponseEntity.badRequest()
               .body(ErrorResponse.builder()
                       .message(message)
                       .status(400)
                       .occuredAt(LocalDateTime.now())
                       .build());
   }
   @ExceptionHandler(CourseNotFoundException.class)
   public ResponseEntity<ErrorResponse>courseNotFound(CourseNotFoundException ex){
	   ErrorResponse error=ErrorResponse.builder()
			   .message(ex.getMessage())
  				.status(HttpStatus.NOT_FOUND.value())
  				.occuredAt(LocalDateTime.now())
  				.build();
	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
   }
   @ExceptionHandler(PlacementNotFoundException.class)
   public ResponseEntity<ErrorResponse>PlacementNotFound(CourseNotFoundException ex){
	   ErrorResponse error=ErrorResponse.builder()
			   .message(ex.getMessage())
  				.status(HttpStatus.NOT_FOUND.value())
  				.occuredAt(LocalDateTime.now())
  				.build();
	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
   }
}
