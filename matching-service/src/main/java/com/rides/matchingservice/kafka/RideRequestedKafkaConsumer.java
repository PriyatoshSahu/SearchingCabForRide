package com.rides.matchingservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import com.rides.matchingservice.Service.MatchingService;

public class RideRequestedKafkaConsumer {

	
	private static final Logger log = LoggerFactory.getLogger(RideRequestedKafkaConsumer.class);

    @Autowired
    private MatchingService matchingService;
    
//    private static final Logger log = LoggerFactory.getLogger(RideRequestedKafkaConsumer.class);

//    @Autowired
//    private MatchingServiceImpl matchingService;

    @KafkaListener(
            topics           = "ride-requested",
            groupId          = "matching-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onRideRequested(RideRequestedEvent event) {
        log.info("Consumed RideRequestedEvent | rideId={} | riderId={} | pickup=({}, {})",
                event.getRideId(), event.getRiderId(),
                event.getPickupLatitude(), event.getPickupLongitude());
        try {
            matchingService.initiateMatching(event);
        } catch (Exception ex) {
            log.error("Unhandled error processing rideId={} : {}",
                    event.getRideId(), ex.getMessage(), ex);
        }
    }

//    @KafkaListener(
//            topics           = "ride-requested",
//            groupId          = "matching-service-group",
//            containerFactory = "kafkaListenerContainerFactory"
//    )
    
//    public void onRideRequested(RideRequestedEvent event) {
//        log.info("Received RideRequestedEvent | rideId={} | riderId={} | pickup=({}, {})",
//                event.getRideId(), event.getRiderId(),
//                event.getPickupLatitude(), event.getPickupLongitude());
//
//        try {
//            matchingService.findAndPublishMatchedDrivers(event);
//        } catch (Exception ex) {
//            log.error("Error processing RideRequestedEvent for rideId={} : {}",
//                    event.getRideId(), ex.getMessage(), ex);
//        }
//    }
}
