package com.rides.rideservice.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rides.rideservice.Dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	
	
	@ExceptionHandler(RideNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleRideNotFoundException(RideNotFoundException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage()));
	}
	
	@ExceptionHandler(RideStatusException.class)
	public ResponseEntity<ApiResponse<Void>> handleRideStatusNotFoundException(RideStatusException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage()));
	}
	
	
}
