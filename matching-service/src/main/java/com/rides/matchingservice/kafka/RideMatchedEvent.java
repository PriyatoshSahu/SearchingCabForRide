package com.rides.matchingservice.kafka;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RideMatchedEvent {

	
	 
		@JsonProperty("rideId")        
		private int rideId;
	    
	 	@JsonProperty("userId")        
	    private int userId;       // rider who requested
	    
	    @JsonProperty("driverId")      
	    private int driverId;     // best matched driver
	    
	    @JsonProperty("driverLatitude")  
	    private double driverLatitude;
	    
	    @JsonProperty("driverLongitude")  
	    private double driverLongitude;
	    
	    @JsonProperty("distanceKm")      
	    private double distanceKm;
	    
	    @JsonProperty("pickupAddress")   
	    private String pickupAddress;
	    
	    @JsonProperty("dropoffAddress")  
	    private String dropoffAddress;
	    
	    @JsonProperty("dropoffLatitude") 
	    private double dropoffLatitude;
	    
	    @JsonProperty("dropoffLongitude")
	    private double dropoffLongitude;
	    
	    @JsonProperty("estimatedFare") 
	    private double estimatedFare;

		public int getRideId() {
			return rideId;
		}

		public void setRideId(int rideId) {
			this.rideId = rideId;
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public int getDriverId() {
			return driverId;
		}

		public void setDriverId(int driverId) {
			this.driverId = driverId;
		}

		public double getDriverLatitude() {
			return driverLatitude;
		}

		public void setDriverLatitude(double driverLatitude) {
			this.driverLatitude = driverLatitude;
		}

		public double getDriverLongitude() {
			return driverLongitude;
		}

		public void setDriverLongitude(double driverLongitude) {
			this.driverLongitude = driverLongitude;
		}

		public double getDistanceKm() {
			return distanceKm;
		}

		public void setDistanceKm(double distanceKm) {
			this.distanceKm = distanceKm;
		}

		public String getPickupAddress() {
			return pickupAddress;
		}

		public void setPickupAddress(String pickupAddress) {
			this.pickupAddress = pickupAddress;
		}

		public String getDropoffAddress() {
			return dropoffAddress;
		}

		public void setDropoffAddress(String dropoffAddress) {
			this.dropoffAddress = dropoffAddress;
		}

		public double getDropoffLatitude() {
			return dropoffLatitude;
		}

		public void setDropoffLatitude(double dropoffLatitude) {
			this.dropoffLatitude = dropoffLatitude;
		}

		public double getDropoffLongitude() {
			return dropoffLongitude;
		}

		public void setDropoffLongitude(double dropoffLongitude) {
			this.dropoffLongitude = dropoffLongitude;
		}

		public double getEstimatedFare() {
			return estimatedFare;
		}

		public void setEstimatedFare(double estimatedFare) {
			this.estimatedFare = estimatedFare;
		}

		public RideMatchedEvent() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	
	
	
	
	
}
