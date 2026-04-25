package com.rides.rideservice.Dto;

import java.time.LocalDateTime;

import org.apache.kafka.shaded.com.google.protobuf.Api;

public class ApiResponse<T> {

	
	private String message;
	private boolean success;
	private T t;
	private LocalDateTime timeStamp;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public T getT() {
		return t;
	}
	public void setT(T t) {
		this.t = t;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	public static <T> ApiResponse<T> success(String msg , T t){
		ApiResponse<T> res = new ApiResponse<T>();
		res.setMessage(msg);
		res.setSuccess(true);
		res.setT(t);
		res.setTimeStamp(LocalDateTime.now());
		return res;
	}
	
	public static <T> ApiResponse<T> error (String msg){
		ApiResponse<T> res = new ApiResponse<T>();
		res.setMessage(msg);
		res.setSuccess(false);
		res.setTimeStamp(LocalDateTime.now());
		return res;
	}
	
	
}
