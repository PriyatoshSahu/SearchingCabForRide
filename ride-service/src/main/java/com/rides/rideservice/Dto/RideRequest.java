package com.rides.rideservice.Dto;

public class RideRequest {

	private int userId;
	private String email;
	private String number;
	private double pickupLongitude;
	private double pickupLatitude;
	private String pickupAddress;
	private double dropoffLatitude;
	private double dropoffLongitude;
	private String dropoffAddress;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public double getPickupLongitude() {
		return pickupLongitude;
	}
	public void setPickupLongitude(double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}
	public double getPickupLatitude() {
		return pickupLatitude;
	}
	public void setPickupLatitude(double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}
	public String getPickupAddress() {
		return pickupAddress;
	}
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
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
	public String getDropoffAddress() {
		return dropoffAddress;
	}
	public void setDropoffAddress(String dropoffAddress) {
		this.dropoffAddress = dropoffAddress;
	}
	
	
}
