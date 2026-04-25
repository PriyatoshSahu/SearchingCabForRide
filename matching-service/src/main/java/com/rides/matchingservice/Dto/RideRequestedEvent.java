package com.rides.matchingservice.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RideRequestedEvent {

	
	@JsonProperty("rideId")
	private int rideId;
    
	@JsonProperty("riderId")        
    private int riderId;
    
    @JsonProperty("pickupLatitude")
    private double pickupLatitude;
    
    @JsonProperty("pickupLongitude")
    private double pickupLongitude;
    
    @JsonProperty("pickupAddress")  
    private String pickupAddress;
    
    @JsonProperty("dropLatitude")  
    private double dropLatitude;
    
    @JsonProperty("dropLongitude") 
    private double dropLongitude;
    
    @JsonProperty("dropAddress")  
    private String dropAddress;
    
    @JsonProperty("estimatedFare") 
    private double estimatedFare;

	public int getRideId() {
		return rideId;
	}

	public void setRideId(int rideId) {
		this.rideId = rideId;
	}

	public int getRiderId() {
		return riderId;
	}

	public void setRiderId(int riderId) {
		this.riderId = riderId;
	}

	public double getPickupLatitude() {
		return pickupLatitude;
	}

	public void setPickupLatitude(double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}

	public double getPickupLongitude() {
		return pickupLongitude;
	}

	public void setPickupLongitude(double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}

	public String getPickupAddress() {
		return pickupAddress;
	}

	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	public double getDropLatitude() {
		return dropLatitude;
	}

	public void setDropLatitude(double dropLatitude) {
		this.dropLatitude = dropLatitude;
	}

	public double getDropLongitude() {
		return dropLongitude;
	}

	public void setDropLongitude(double dropLongitude) {
		this.dropLongitude = dropLongitude;
	}

	public String getDropAddress() {
		return dropAddress;
	}

	public void setDropAddress(String dropAddress) {
		this.dropAddress = dropAddress;
	}

	public double getEstimatedFare() {
		return estimatedFare;
	}

	public void setEstimatedFare(double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}

	public RideRequestedEvent() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
