package com.rides.locationservice.dto;

import java.time.LocalDateTime;

public class ApiResponse<T> {
	
	
	
	private String message;
	private boolean success;
	private T data;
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
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	public static <T> ApiResponse<T> error(String msg) {
		
		ApiResponse<T> res = new ApiResponse();
		res.setMessage(msg);
		res.setSuccess(false);
		res.setTimeStamp(LocalDateTime.now());
		return res;
	}
	
	public static <T> ApiResponse<T> success(String message,T t){
		ApiResponse<T> res = new ApiResponse<T>();
		res.setData(t);
		res.setMessage(message);
		res.setSuccess(true);
		res.setTimeStamp(LocalDateTime.now());
		return res;
	}
	
	
	public ApiResponse(String message, boolean success, T data, LocalDateTime timeStamp) {
		super();
		this.message = message;
		this.success = success;
		this.data = data;
		this.timeStamp = timeStamp;
	}
	public ApiResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
