package com.rides.rideservice.Kafka;

import java.util.List;

public class DriverMatchedEvent {

	
	private int rideId;
    private List<Integer> driverIds;   // nearest → farthest

    public DriverMatchedEvent() {}

    public DriverMatchedEvent(int rideId, List<Integer> driverIds) {
        this.rideId    = rideId;
        this.driverIds = driverIds;
    }

    public int getRideId()                   { return rideId; }
    public void setRideId(int rideId)        { this.rideId = rideId; }

    public List<Integer> getDriverIds()              { return driverIds; }
    public void setDriverIds(List<Integer> driverIds){ this.driverIds = driverIds; }
}
