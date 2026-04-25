package com.rides.rideservice.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.rides.rideservice.Dto.RideRequest;
import com.rides.rideservice.Dto.RideResponse;
import com.rides.rideservice.Entity.Ride;
import com.rides.rideservice.Entity.Ride.RideStatus;
import com.rides.rideservice.Exception.RideNotFoundException;
import com.rides.rideservice.Exception.RideStatusException;
import com.rides.rideservice.Kafka.KafkaConfig;
import com.rides.rideservice.Kafka.RideRequestedEvent;
import com.rides.rideservice.Repo.RideRepo;

@Service
public class RideServiceImpl {

	
	private static final Logger log = LoggerFactory.getLogger(RideServiceImpl.class);

    @Autowired
    private RideRepo rideRepository;

    @Autowired
    private KafkaTemplate<String, RideRequestedEvent> kafkaTemplate;
    

    public RideResponse requestRide(RideRequest request) {
        log.info("New ride request from rider: {}", request.getUserId());

        Ride ride = new Ride();
        ride.setUserId(request.getUserId());
        ride.setPickupLatitude(request.getPickupLatitude());
        ride.setPickupLongitude(request.getPickupLongitude());
        ride.setPickupAddress(request.getPickupAddress());
        ride.setDropoffLatitude(request.getDropoffLatitude());
        ride.setDropoffLongitude(request.getDropoffLongitude());
        ride.setDropoffAddress(request.getDropoffAddress());
        ride.setStatus(RideStatus.REQUESTED);
        ride.setEstimatedFare(calculateEstimateFare(request));

        Ride savedRide = rideRepository.save(ride);
        log.info("Ride saved to DB with ID: {}", savedRide.getId());

        // ✅ Step 2: Build the Kafka event from saved ride
        RideRequestedEvent event = new RideRequestedEvent(
                savedRide.getId(),
                savedRide.getUserId(),
                savedRide.getPickupLatitude(),
                savedRide.getPickupLongitude(),
                savedRide.getPickupAddress(),
                savedRide.getDropoffLatitude(),
                savedRide.getDropoffLongitude(),
                savedRide.getDropoffAddress(),
                savedRide.getEstimatedFare()
        );

        // ✅ Step 3: Publish event to Kafka topic
        CompletableFuture<SendResult<String, RideRequestedEvent>> future =
                kafkaTemplate.send(
                        KafkaConfig.RIDE_REQUESTED_TOPIC,   // topic name
                        String.valueOf(savedRide.getId()),  // key (used for partitioning)
                        event                               // actual message/payload
                );

        // ✅ Step 4: Handle success or failure of Kafka publish
        future.whenComplete((result, ex) -> {
            if (ex != null) {
                // Kafka publish FAILED
                log.error("Failed to publish RideRequestedEvent for rideId: {} | Error: {}",
                        savedRide.getId(), ex.getMessage());
            } else {
                // Kafka publish SUCCEEDED
                log.info("RideRequestedEvent published | rideId: {} | topic: {} | partition: {} | offset: {}",
                        savedRide.getId(),
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()
                );
            }
        });

        // ✅ Step 5: Return response to client
        return mapEntityToDto(savedRide);
    }
    
    
    
    private double calculateEstimateFare(RideRequest request) {
        // Simple formula: base fare + per km charge
        double baseFare = 30.0;
        double perKmRate = 12.0;

        double distanceKm = calculateDistance(
                request.getPickupLatitude(), request.getPickupLongitude(),
                request.getDropoffLatitude(), request.getDropoffLongitude()
        );

        return baseFare + (perKmRate * distanceKm);
    }

    // Haversine formula to calculate distance between two coordinates
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }
    
    
    
    public RideResponse updateRideWithDriver(int rideId, int driverId) {
    	Ride ride = rideRepository.findById(rideId).orElseThrow(()-> new RideNotFoundException("not found with ride id "));
    	
    	ride.setDriverId(driverId);
    	ride.setStatus(RideStatus.ACCEPTED);
    	
    	rideRepository.save(ride);
    	
    	RideResponse mapEntityToDto = mapEntityToDto(ride);
    	return mapEntityToDto;
    	
    }
    
    

    // ─── 6. Get all rides for a user ──────────────────────────────────────────
    public List<RideResponse> getRidesByUser(int userId) {
        return rideRepository.findByUserId(userId)
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }
    
    public List<RideResponse> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }
    
    
    
    public RideResponse starteRide(int rideId) {
    	Ride ride = rideRepository.findById(rideId).orElseThrow(()-> new RideNotFoundException("not found with ride id "));

    	if(ride.getStatus()!= RideStatus.ACCEPTED) {
    		throw new RideStatusException("the ride without Accept cannot start " + ride.getStatus());
    	}
    	
    	ride.setStartedTime(LocalDateTime.now());
    	ride.setStatus(RideStatus.STARTED);
    	
    	rideRepository.save(ride);
    	RideResponse mapEntityToDto = mapEntityToDto(ride);
    	return mapEntityToDto;
    }
    
    
    
    public RideResponse completeRide(int rideId) {
    	Ride ride = rideRepository.findById(rideId).orElseThrow(()-> new RideNotFoundException("not found with ride id "));

    	if(ride.getStatus()!= RideStatus.STARTED) {
    		throw new RideStatusException("the ride without START cannot END " + ride.getStatus());
    	}
    	
    	ride.setStatus(RideStatus.COMPLETED);
    	ride.setCompletedTime(LocalDateTime.now());
    	ride.setActualFare(ride.getActualFare());
    	rideRepository.save(ride);
    	return mapEntityToDto(ride);
    }
    
    
    public RideResponse cancelRide(int rideId, String reasonForCancel) {
    	Ride ride = rideRepository.findById(rideId).orElseThrow(()-> new RideNotFoundException("not found with ride id "));

    	ride.setStatus(RideStatus.CANCELED);
    	rideRepository.save(ride);
    	return mapEntityToDto(ride);
    	
    }
    
    public RideResponse getRideById(int rideId) {
    	Ride ride = rideRepository.findById(rideId).orElseThrow(()-> new RideNotFoundException("not found with ride id "));
    	return mapEntityToDto(ride);
    }
    
    public List<RideResponse> getAllRideByUserId(int userId){
    	List<Ride> byUserId = rideRepository.findByUserId(userId);
    	return byUserId.stream().map( e ->mapEntityToDto(e)).collect(Collectors.toList());
    }
    
    public List<RideResponse> getRidesByUserAndStatus(int userId, RideStatus status) {
        return rideRepository.findByUserIdAndStatus(userId, status)
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // ─── 8. Get all rides assigned to a driver ────────────────────────────────
    public List<RideResponse> getRidesByDriver(int driverId) {
        return rideRepository.findByDriverId(driverId)
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }
    
    

    
    
    
    
    // Convert Ride entity → RideResponse DTO
    private RideResponse mapEntityToDto(Ride ride) {
        RideResponse response = new RideResponse();
        response.setId(ride.getId());
        response.setUserId(ride.getUserId());
        response.setPickupAddress(ride.getPickupAddress());
        response.setDropoffAddress(ride.getDropoffAddress());
        response.setStatus(ride.getStatus());
        response.setEstimatedFare(ride.getEstimatedFare());
        return response;
    }
    
    
}
