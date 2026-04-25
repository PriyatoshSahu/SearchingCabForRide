package com.rides.locationservice.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
	
	
	@Value("${spring.redis.host}")
    private String host;

    @Value("${spring.redis.port}")
    private int port;
    
    
	@Bean
    public RedisConnectionFactory redisConnectionFactory() {
        return new LettuceConnectionFactory(host, port);
        // Lettuce is the default Redis client in Spring Boot
        // Alternative: JedisConnectionFactory
    }
	
	
	
	@Bean
    public RedisTemplate<String, String> redisTemplate(RedisConnectionFactory factory) {
        
        RedisTemplate<String, String> template = new RedisTemplate<>();
        
        template.setConnectionFactory(factory);

        // Serializers — tell Redis how to convert Java objects to bytes
        template.setKeySerializer(new StringRedisSerializer());       // keys as String
        template.setValueSerializer(new StringRedisSerializer());     // values as String
        template.setHashKeySerializer(new StringRedisSerializer());   // hash keys as String
        template.setHashValueSerializer(new StringRedisSerializer()); // hash values as String

        template.afterPropertiesSet();
        return template;
    }

}
