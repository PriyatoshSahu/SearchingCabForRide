package com.rides.locationservice.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Metric;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.connection.RedisGeoCommands.GeoLocation;
import org.springframework.data.redis.core.RedisTemplate;

import com.rides.locationservice.dto.DriverLocation_Request;
import com.rides.locationservice.dto.NearByDriverResponse;

public class LocationServiceImpl {

	
	private static final String DRIVER_GEO_KEY = "drivers:location";
	
	private final RedisTemplate<String, String> redisTemplate = new RedisTemplate<String, String>();
	
	public DriverLocation_Request updateDriverLocation(DriverLocation_Request req) {
		Point point = new Point(req.getLongitude(),req.getLatitude());
		redisTemplate.opsForGeo().add(DRIVER_GEO_KEY, point, String.valueOf(req.getDriverId()));
		return req;
	}
	
	
	
	public List<NearByDriverResponse> getNearestDriver(double latitude , double longitude , double radius){
		
		Point point = new Point(latitude, longitude);
		
		Circle circle = new Circle(point,new Distance(radius,Metrics.KILOMETERS));
		
		GeoResults<GeoLocation<String>> result = redisTemplate.opsForGeo()
				.radius(DRIVER_GEO_KEY, circle, 
						RedisGeoCommands.GeoRadiusCommandArgs
						.newGeoRadiusArgs()
						.includeCoordinates()
						.includeDistance()
						.sortAscending()
						.limit(5));
		
		
		List<NearByDriverResponse> respon = new ArrayList<NearByDriverResponse>();
		
		
		if(result!=null) {
		
			result.getContent().forEach(results -> {
			    GeoLocation<String> content = results.getContent();

			    respon.add(new NearByDriverResponse(
			        Integer.parseInt(content.getName()),          // String → int
			        content.getPoint().getX(),
			        content.getPoint().getY(),
			        (int) results.getDistance().getValue()        // double → int cast
			    ));
			});
			
	}
		return respon;
	}
	
	
	
	public void removeDriver(int driverId) {
		
		redisTemplate.opsForGeo().remove(DRIVER_GEO_KEY,String.valueOf(driverId));
	}
	
}
