package com.rides.locationservice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rides.locationservice.Service.LocationServiceImpl;
import com.rides.locationservice.dto.ApiResponse;
import com.rides.locationservice.dto.DriverLocation_Request;
import com.rides.locationservice.dto.NearByDriverResponse;

@RestController("/api/location")
public class LocationController {
	
	@Autowired
	private LocationServiceImpl locationServiceImpl;
	
//	@Autowired
//    private LocationServiceImpl locationServiceImpl;

    /**
     * POST /api/location/driver/update
     * Called by drivers to push their current GPS position.
     */
    @PostMapping("/driver/update")
    public ResponseEntity<ApiResponse<DriverLocation_Request>> updateDriverLocation(
            @RequestBody DriverLocation_Request req) {

        DriverLocation_Request updated = locationServiceImpl.updateDriverLocation(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Driver location updated", updated));
    }

    /**
     * GET /api/location/drivers/nearby?latitude=..&longitude=..&radius=..
     * Called by matching-service to fetch nearest drivers around a pickup point.
     */
    @GetMapping("/drivers/nearby")
    public ResponseEntity<ApiResponse<List<NearByDriverResponse>>> getNearbyDrivers(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5.0") double radius) {

        List<NearByDriverResponse> drivers = locationServiceImpl.getNearestDriver(latitude, longitude, radius);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Nearby drivers fetched", drivers));
    }

    /**
     * DELETE /api/location/driver/{driverId}
     * Remove a driver from the geo index (goes offline / completes ride).
     */
    @DeleteMapping("/driver/{driverId}")
    public ResponseEntity<ApiResponse<String>> removeDriver(@PathVariable int driverId) {
        locationServiceImpl.removeDriver(driverId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Driver removed from location index", "driverId=" + driverId));
    }
	
	

}
