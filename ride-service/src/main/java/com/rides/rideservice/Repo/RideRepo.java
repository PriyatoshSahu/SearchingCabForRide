package com.rides.rideservice.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rides.rideservice.Dto.RideResponse;
import com.rides.rideservice.Entity.Ride;
import com.rides.rideservice.Entity.Ride.RideStatus;

public interface RideRepo extends JpaRepository<Ride, Integer>{

	List<Ride> findByUserId(int userId);
	
	List<Ride> findByUserIdAndStatus(int userId, RideStatus status);

    List<Ride> findByDriverId(int driverId);

    List<Ride> findByStatus(RideStatus status);

}
