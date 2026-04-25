package com.rides.rideservice.Kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

	
	public static final String RIDE_REQUESTED_TOPIC = "ride-requested";  // topic name
	
	public static final String DRIVER_MATCHED_TOPIC = "driver-matched";  // topic name


    @Bean
    public NewTopic rideRequestedTopic() {
        return TopicBuilder
                .name(RIDE_REQUESTED_TOPIC)
                .partitions(3)       // 3 partitions for parallel processing
                .replicas(1)         // 1 replica (use 3 in production)
                .build();
    }
    
    @Bean
    public NewTopic matchingServiceTopic() {
        return TopicBuilder
                .name(DRIVER_MATCHED_TOPIC)
                .partitions(3)       // 3 partitions for parallel processing
                .replicas(1)         // 1 replica (use 3 in production)
                .build();
    }
}
