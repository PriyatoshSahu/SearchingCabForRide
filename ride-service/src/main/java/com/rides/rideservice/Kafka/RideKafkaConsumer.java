package com.rides.rideservice.Kafka;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import com.rides.rideservice.Entity.Ride.RideStatus;
import com.rides.rideservice.Repo.RideRepo;

public class RideKafkaConsumer {

	
	private static final Logger log = LoggerFactory.getLogger(RideKafkaConsumer.class);

    @Autowired
    private RideRepo rideRepo;

    @KafkaListener(
            topics    = KafkaConfig.DRIVER_MATCHED_TOPIC,
            groupId   = "ride-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onDriverMatched(DriverMatchedEvent event) {
        log.info("Received DriverMatchedEvent for rideId={}, drivers={}",
                event.getRideId(), event.getDriverIds());

        List<Integer> drivers = event.getDriverIds();
        if (drivers == null || drivers.isEmpty()) {
            log.warn("No drivers in DriverMatchedEvent for rideId={}", event.getRideId());
            return;
        }

        rideRepo.findById(event.getRideId()).ifPresentOrElse(ride -> {
            // Only process rides still waiting for a driver
            if (ride.getStatus() != RideStatus.MATCHING && ride.getStatus() != RideStatus.REQUESTED) {
                log.warn("Ride {} is already in status {}; skipping driver assignment",
                        ride.getId(), ride.getStatus());
                return;
            }

            // Select the nearest driver (first in sorted list)
            int assignedDriver = drivers.get(0);
            ride.setDriverId(assignedDriver);
            ride.setStatus(RideStatus.ACCEPTED);
            rideRepo.save(ride);

            log.info("Ride {} assigned to driver {} | status -> ACCEPTED",
                    ride.getId(), assignedDriver);

        }, () -> log.error("Ride {} not found when processing DriverMatchedEvent", event.getRideId()));
    }
}
