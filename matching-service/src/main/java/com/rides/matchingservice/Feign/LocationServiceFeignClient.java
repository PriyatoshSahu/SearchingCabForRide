package com.rides.matchingservice.Feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

import com.rides.matchingservice.Dto.LocationApiResponse;
import com.rides.matchingservice.Dto.NearByDriverResponse;

@FeignClient(name = "Location-Service")
public interface LocationServiceFeignClient {
	
	@GetMapping("/api/location/get/nearest/driver")
	public List<NearByDriverResponse>getNearestDriver(@RequestParam double latitude ,@RequestParam double longitude ,@RequestParam double radius);

	
	@GetMapping("/api/location/drivers/nearby")
    LocationApiResponse getNearbyDrivers(
            @RequestParam("latitude")  double latitude,
            @RequestParam("longitude") double longitude,
            @RequestParam("radius")    double radiusKm
    );

    /**
     * Convenience method — returns only the driver list, skipping the wrapper.
     * Uses a default method so we don't need an extra service-layer call.
     */
//    default List<NearByDriverResponse> getNearestDriver(
//            double latitude, double longitude, double radiusKm) {
//        LocationApiResponse response = getNearbyDrivers(latitude, longitude, radiusKm);
//        if (response != null && response.isSuccess() && response.getData() != null) {
//            return response.getData();
//        }
//        return java.util.Collections.emptyList();
//    }

    /**
     * POST /api/location/driver/update
     * Update a driver's current GPS position.
     */
    @PostMapping("/api/location/driver/update")
    void updateDriverLocation(@RequestBody Object driverLocationRequest);

    /**
     * DELETE /api/location/driver/{driverId}
     * Remove driver from the geo index.
     */
    @DeleteMapping("/api/location/driver/{driverId}")
    void removeDriver(@PathVariable("driverId") int driverId);
}
