package com.rides.matchingservice.Dto;

import java.util.List;

public class LocationApiResponse {

	
	 private boolean success;
	    private String  message;
	    private List<NearByDriverResponse> data;
		public boolean isSuccess() {
			return success;
		}
		public void setSuccess(boolean success) {
			this.success = success;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public List<NearByDriverResponse> getData() {
			return data;
		}
		public void setData(List<NearByDriverResponse> data) {
			this.data = data;
		}
	    
	    
}
