package com.rides.locationservice.dto;

public class NearByDriverResponse {
	
	private int driverId;
	private double latitude;
	private double longitude;
	private double distanceInKm;
	public int getDriverId() {
		return driverId;
	}
	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}
	public double getLatitude() {
		return latitude;
	}
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	public double getLongitude() {
		return longitude;
	}
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	public double getDistanceInKm() {
		return distanceInKm;
	}
	public void setDistanceInKm(double distanceInKm) {
		this.distanceInKm = distanceInKm;
	}
	public NearByDriverResponse(int driverId, double latitude, double longitude, double distanceInKm) {
		super();
		this.driverId = driverId;
		this.latitude = latitude;
		this.longitude = longitude;
		this.distanceInKm = distanceInKm;
	}
	public NearByDriverResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
