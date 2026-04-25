package com.rides.rideservice.Kafka;

public class RideRequestedEvent {

	
		private int rideId;
	    private int riderId;
	    private double pickupLatitude;
	    private double pickupLongitude;
	    private String pickupAddress;
	    private double dropLatitude;
	    private double dropLongitude;
	    private String dropAddress;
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
		public RideRequestedEvent(int rideId, int riderId, double pickupLatitude, double pickupLongitude,
				String pickupAddress, double dropLatitude, double dropLongitude, String dropAddress,
				double estimatedFare) {
			super();
			this.rideId = rideId;
			this.riderId = riderId;
			this.pickupLatitude = pickupLatitude;
			this.pickupLongitude = pickupLongitude;
			this.pickupAddress = pickupAddress;
			this.dropLatitude = dropLatitude;
			this.dropLongitude = dropLongitude;
			this.dropAddress = dropAddress;
			this.estimatedFare = estimatedFare;
		}
		
	    
	    
	    
	    
}
