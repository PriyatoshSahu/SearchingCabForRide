package com.rides.locationservice.dto;

public class DriverLocation_Request {

	
	private int driverId;
	private double latitude;
	private double longitude;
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
	public DriverLocation_Request(int driverId, double latitude, double longitude) {
		super();
		this.driverId = driverId;
		this.latitude = latitude;
		this.longitude = longitude;
	}
	public DriverLocation_Request() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
