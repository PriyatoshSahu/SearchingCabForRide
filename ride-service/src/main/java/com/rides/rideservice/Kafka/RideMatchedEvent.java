package com.rides.rideservice.Kafka;

public class RideMatchedEvent {

	
	private int rideId;
    private int riderId;
    private int driverId;
    private double driverLatitude;
    private double driverLongitude;
    private double distanceToPickupKm;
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
	public double getDistanceToPickupKm() {
		return distanceToPickupKm;
	}
	public void setDistanceToPickupKm(double distanceToPickupKm) {
		this.distanceToPickupKm = distanceToPickupKm;
	}
    
    
    
}
