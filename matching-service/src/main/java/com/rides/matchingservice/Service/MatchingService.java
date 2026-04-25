package com.rides.matchingservice.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.rides.matchingservice.Dto.NearByDriverResponse;
import com.rides.matchingservice.Feign.LocationServiceFeignClient;
import com.rides.matchingservice.kafka.RideMatchedEvent;
import com.rides.matchingservice.kafka.RideRequestedEvent;

@Service
public class MatchingService {

	
	    @Autowired
	    private LocationServiceFeignClient locationServiceClient;

	    @Autowired
	    private KafkaTemplate<String, RideMatchedEvent> kafkaTemplate;
	    
	    private double searchRadiusKm;
   
	    
	    private static final Logger log = LoggerFactory.getLogger(MatchingService.class);

	    public static final String DRIVER_MATCHED_TOPIC = "driver-matched";

//	    @Value("${matching.search.radius.km:5.0}")
//	    private double searchRadiusKm;

//	    @Autowired
//	    private LocationServiceFeignClient locationServiceClient;

//	    @Autowired
//	    private KafkaTemplate<String, RideMatchedEvent> kafkaTemplate;

	    /**
	     * Core matching flow:
	     * 1. Call location-service via Feign to get nearby drivers (sorted nearest first).
	     * 2. Pick the best (nearest available) driver.
	     * 3. Build a RideMatchedEvent with full driver + ride details.
	     * 4. Publish to "driver-matched" Kafka topic.
	     * 5. ride-service consumes and assigns the driver.
	     */
	    public void initiateMatching(RideRequestedEvent event) {
	        log.info("Initiating matching for rideId={} | pickup=({}, {})",
	                event.getRideId(), event.getPickupLatitude(), event.getPickupLongitude());

	        // ── Step 1: Fetch nearby drivers from location-service via Feign ──────
	        List<NearByDriverResponse> nearbyDrivers = locationServiceClient.getNearestDriver(
	                event.getPickupLatitude(),
	                event.getPickupLongitude(),
	                searchRadiusKm
	        );

	        if (nearbyDrivers == null || nearbyDrivers.isEmpty()) {
	            log.warn("No drivers found within {}km for rideId={}", searchRadiusKm, event.getRideId());
	            // TODO (production): retry after delay or send "no drivers available" notification to rider
	            return;
	        }

	        log.info("Found {} drivers for rideId={}", nearbyDrivers.size(), event.getRideId());

	        // ── Step 2: Select the best driver ────────────────────────────────────
	        // List is already sorted nearest-first by location-service (sortAscending in Redis GEO query)
	        Optional<NearByDriverResponse> bestDriver = findBestDriver(nearbyDrivers);

	        // BUG FIX: original code used (driver==null && driver.isEmpty()) — NPE if null;
	        // correct guard is || not &&
	        if (bestDriver == null || bestDriver.isEmpty()) {
	            log.warn("Could not select a driver for rideId={}", event.getRideId());
	            return;
	        }

	        NearByDriverResponse selected = bestDriver.get();
	        log.info("Selected driverId={} at distance={}km for rideId={}",
	                selected.getDriverId(), selected.getDistanceInKm(), event.getRideId());

	        // ── Step 3: Build the matched event ───────────────────────────────────
	        RideMatchedEvent matchedEvent = new RideMatchedEvent();
	        matchedEvent.setRideId(event.getRideId());
	        matchedEvent.setUserId(event.getRiderId());           // rider who requested
	        matchedEvent.setDriverId(selected.getDriverId());    // matched driver
	        matchedEvent.setDriverLatitude(selected.getLatitude());
	        matchedEvent.setDriverLongitude(selected.getLongitude());
	        matchedEvent.setDistanceKm(selected.getDistanceInKm());
	        matchedEvent.setPickupAddress(event.getPickupAddress());
	        matchedEvent.setDropoffAddress(event.getDropAddress());
	        matchedEvent.setDropoffLatitude(event.getDropLatitude());
	        matchedEvent.setDropoffLongitude(event.getDropLongitude());
	        matchedEvent.setEstimatedFare(event.getEstimatedFare());

	        // ── Step 4: Publish to Kafka ───────────────────────────────────────────
	        publishMatchedEvent(matchedEvent);
	    }

	    // ─── Private helpers ──────────────────────────────────────────────────────

	    /**
	     * Strategy: pick the nearest driver (index 0 — list already sorted by Redis GEO).
	     * Wrapped in Optional so callers handle the empty case explicitly.
	     *
	     * This can be extended later to filter by driver rating, vehicle type, etc.
	     */
	    private Optional<NearByDriverResponse> findBestDriver(List<NearByDriverResponse> drivers) {
	        if (drivers == null || drivers.isEmpty()) {
	            return Optional.empty();
	        }
	        // Nearest driver is first in the list (sorted ascending by Redis GEO radius query)
	        return Optional.of(drivers.get(0));
	    }

	    /**
	     * Publish RideMatchedEvent to Kafka "driver-matched" topic.
	     * ride-service consumes this to assign the driver to the ride.
	     */
	    private void publishMatchedEvent(RideMatchedEvent event) {
	        kafkaTemplate.send(DRIVER_MATCHED_TOPIC, String.valueOf(event.getRideId()), event)
	                .whenComplete((result, ex) -> {
	                    if (ex != null) {
	                        log.error("Failed to publish RideMatchedEvent for rideId={} : {}",
	                                event.getRideId(), ex.getMessage());
	                    } else {
	                        log.info("RideMatchedEvent published | rideId={} | driverId={} | partition={} | offset={}",
	                                event.getRideId(),
	                                event.getDriverId(),
	                                result.getRecordMetadata().partition(),
	                                result.getRecordMetadata().offset());
	                    }
	                });
	    }
	    
//	    public void initiateMatching(RideRequestedEvent event) {
//	    	
//	    	
//        List<NearByDriverResponse> nearbyDrivers = locationServiceClient.getNearestDriver(
//                event.getPickupLatitude(),
//                event.getPickupLongitude(),
//                searchRadiusKm
//        ); 
//        
//        if (nearbyDrivers == null || nearbyDrivers.isEmpty()) {
////            log.warn("No drivers found within {}km for rideId={}", searchRadiusKm, event.getRideId());
//            // In production: retry after delay, or notify rider with "no drivers available"
//            return;
//        }
//        
//        
//        
//        Optional<NearByDriverResponse> driver = findestDriver(nearbyDrivers);
//        
//        
//        if(driver==null && driver.isEmpty()) {
//        	System.out.println("no found");
//        	return;
//        }
//        
//        NearByDriverResponse nearByDriverResponse = driver.get();
//        
//        RideMatchedEvent events = new RideMatchedEvent();
//        events.setRideId(event.getRideId());
//        events.setUserId(event.getRiderId());
//        event.setDropLongitude(events.getDropoffLongitude());
//        event.setDropLongitude(events.getDropoffLongitude());
//        
//        
//        
//	   }
	    
	    
	    
	    
	    
	    
}
