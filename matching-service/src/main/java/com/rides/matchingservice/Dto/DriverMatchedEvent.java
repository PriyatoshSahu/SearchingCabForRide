package com.rides.matchingservice.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DriverMatchedEvent {

	
	 	@JsonProperty("rideId")
	    private int rideId;

	    @JsonProperty("driverIds")
	    private List<Integer> driverIds;

		public int getRideId() {
			return rideId;
		}

		public void setRideId(int rideId) {
			this.rideId = rideId;
		}

		public List<Integer> getDriverIds() {
			return driverIds;
		}

		public void setDriverIds(List<Integer> driverIds) {
			this.driverIds = driverIds;
		} 
	    
	    
}
