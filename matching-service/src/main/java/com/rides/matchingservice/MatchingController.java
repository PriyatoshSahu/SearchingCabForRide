package com.rides.matchingservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rides.matchingservice.Service.MatchingService;
import com.rides.matchingservice.kafka.RideRequestedEvent;

public class MatchingController {

	
	@Autowired
    private MatchingService matchingService;

    @PostMapping("/trigger")
    public ResponseEntity<String> triggerMatching(
            @RequestParam int    rideId,
            @RequestParam int    riderId,
            @RequestParam double pickupLatitude,
            @RequestParam double pickupLongitude,
            @RequestParam(defaultValue = "") String pickupAddress,
            @RequestParam double dropLatitude,
            @RequestParam double dropLongitude,
            @RequestParam(defaultValue = "") String dropAddress,
            @RequestParam(defaultValue = "0") double estimatedFare) {

        RideRequestedEvent event = new RideRequestedEvent();
        event.setRideId(rideId);
        event.setRiderId(riderId);
        event.setPickupLatitude(pickupLatitude);
        event.setPickupLongitude(pickupLongitude);
        event.setPickupAddress(pickupAddress);
        event.setDropLatitude(dropLatitude);
        event.setDropLongitude(dropLongitude);
        event.setDropAddress(dropAddress);
        event.setEstimatedFare(estimatedFare);

        matchingService.initiateMatching(event);
        return ResponseEntity.ok("Matching triggered for rideId=" + rideId);
    }
}
