package com.rides.rideservice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rides.rideservice.Dto.ApiResponse;
import com.rides.rideservice.Dto.RideRequest;
import com.rides.rideservice.Dto.RideResponse;
import com.rides.rideservice.Entity.Ride.RideStatus;
import com.rides.rideservice.Service.RideServiceImpl;

@RestController
@RequestMapping("/api/ride")
public class RideController {

	
	@Autowired
	private RideServiceImpl rideService;
	
	@PostMapping("/request")
    public ResponseEntity<ApiResponse<RideResponse>> requestRide(
            @RequestBody RideRequest request) {
        RideResponse response = rideService.requestRide(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Ride requested successfully", response));
    }

    /**
     * GET /api/ride/{rideId}
     * Fetch a single ride by its ID.
     */
    @GetMapping("/{rideId}")
    public ResponseEntity<ApiResponse<RideResponse>> getRideById(
            @PathVariable int rideId) {
        return ResponseEntity.ok(
                ApiResponse.success("Ride fetched", rideService.getRideById(rideId)));
    }

    /**
     * GET /api/ride/user/{userId}
     * Get all rides for a given user. Optionally filter by status.
     * e.g. GET /api/ride/user/5?status=COMPLETED
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<RideResponse>>> getRidesByUser(
            @PathVariable int userId,
            @RequestParam(required = false) RideStatus status) {

        List<RideResponse> rides = (status != null)
                ? rideService.getRidesByUserAndStatus(userId, status)
                : rideService.getRidesByUser(userId);

        return ResponseEntity.ok(ApiResponse.success("Rides fetched", rides));
    }

    /**
     * GET /api/ride/driver/{driverId}
     * Get all rides assigned to a given driver.
     */
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<ApiResponse<List<RideResponse>>> getRidesByDriver(
            @PathVariable int driverId) {
        return ResponseEntity.ok(
                ApiResponse.success("Driver rides fetched",
                        rideService.getRidesByDriver(driverId)));
    }

    /**
     * GET /api/ride/all
     * Admin endpoint — returns all rides in the system.
     */
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<RideResponse>>> getAllRides() {
        return ResponseEntity.ok(
                ApiResponse.success("All rides fetched", rideService.getAllRides()));
    }

    /**
     * PATCH /api/ride/{rideId}/start
     * Driver starts the ride (rider is picked up).
     */
    @PatchMapping("/{rideId}/start")
    public ResponseEntity<ApiResponse<RideResponse>> startRide(
            @PathVariable int rideId) {
        return ResponseEntity.ok(
                ApiResponse.success("Ride started", rideService.starteRide(rideId)));
    }

    /**
     * PATCH /api/ride/{rideId}/complete
     * Mark the ride as completed.
     */
    @PatchMapping("/{rideId}/complete")
    public ResponseEntity<ApiResponse<RideResponse>> completeRide(
            @PathVariable int rideId) {
        return ResponseEntity.ok(
                ApiResponse.success("Ride completed", rideService.completeRide(rideId)));
    }

    /**
     * PATCH /api/ride/{rideId}/cancel
     * Cancel a ride (by rider or driver).
     */
    @PatchMapping("/{rideId}/cancel")
    public ResponseEntity<ApiResponse<RideResponse>> cancelRide(
            @PathVariable int rideId,
            @RequestParam String reasonForCancel) {
        return ResponseEntity.ok(
                ApiResponse.success("Ride cancelled", rideService.cancelRide(rideId,reasonForCancel)));
    }

    /**
     * PATCH /api/ride/{rideId}/pay
     * Mark a completed ride as paid.
     * e.g. PATCH /api/ride/3/pay?source=UPI
     */
//    @PatchMapping("/{rideId}/pay")
//    public ResponseEntity<ApiResponse<RideResponse>> markAsPaid(
//            @PathVariable int rideId,
//            @RequestParam(defaultValue = "CASH") String source) {
//        return ResponseEntity.ok(
//                ApiResponse.success("Ride marked as paid",
//                        rideService.markAsPaid(rideId, source)));
//    }
}
