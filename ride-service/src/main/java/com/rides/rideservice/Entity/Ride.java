package com.rides.rideservice.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;

@Entity
public class Ride {

	
	private int id;
	private int userId;
	private int driverId;
	private String userEmail;
	private String number;
	private double pickupLongitude;
	private double pickupLatitude;
	private String pickupAddress;
	private double dropoffLatitude;
	private double dropoffLongitude;
	private String dropoffAddress;
	private LocalDateTime createdTime;
	private LocalDateTime updatedTime;
	private LocalDateTime startedTime;
	private LocalDateTime completedTime;
	private double estimatedFare;
	private double actualFare;
	private boolean paid;
	private String paidSource;
	
	private RideStatus status;
	
	public enum RideStatus{
		REQUESTED , ACCEPTED , COMPLETED , PICKEDUP,MATCHING,STARTED,CANCELED
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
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
	public LocalDateTime getCreatedTime() {
		return createdTime;
	}
	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}
	public LocalDateTime getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(LocalDateTime updatedTime) {
		this.updatedTime = updatedTime;
	}
	public LocalDateTime getStartedTime() {
		return startedTime;
	}
	public void setStartedTime(LocalDateTime startedTime) {
		this.startedTime = startedTime;
	}
	public LocalDateTime getCompletedTime() {
		return completedTime;
	}
	public void setCompletedTime(LocalDateTime completedTime) {
		this.completedTime = completedTime;
	}
	public RideStatus getStatus() {
		return status;
	}
	public void setStatus(RideStatus status) {
		this.status = status;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public double getEstimatedFare() {
		return estimatedFare;
	}
	public void setEstimatedFare(double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}
	public double getActualFare() {
		return actualFare;
	}
	public void setActualFare(double actualFare) {
		this.actualFare = actualFare;
	}
	public boolean isPaid() {
		return paid;
	}
	public void setPaid(boolean paid) {
		this.paid = paid;
	}
	public String getPaidSource() {
		return paidSource;
	}
	public void setPaidSource(String paidSource) {
		this.paidSource = paidSource;
	}
	
	
	
	
	
	
	
}
