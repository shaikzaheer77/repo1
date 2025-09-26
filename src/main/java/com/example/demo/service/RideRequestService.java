//package com.example.demo.service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.DTO.RideRequestDTO;
//import com.example.demo.model.DriverLocation;
//import com.example.demo.model.RideRequest;
//import com.example.demo.model.User;
//import com.example.demo.repository.RideRequestRepository;
//import com.example.demo.repository.UserRepository;
//
//@Service
//public class RideRequestService {
//
//    @Autowired
//    private RideRequestRepository rideRequestRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private DriverLocationService driverLocationService;
//
//    public RideRequest requestRide(RideRequestDTO dto) {
//        User rider = userRepository.findById(dto.getRiderId())
//            .orElseThrow(() -> new RuntimeException("Rider not found"));
//
//        List<DriverLocation> nearbyDrivers = driverLocationService
//            .getNearbyDrivers(dto.getPickupLat(), dto.getPickupLng(), 3.0); // 3km range
//
//        if (nearbyDrivers.isEmpty()) {
//            throw new RuntimeException("No nearby drivers found");
//        }
//
//        User assignedDriver = nearbyDrivers.get(0).getDriver(); // pick first for now
//
//        RideRequest ride = new RideRequest();
//        ride.setRider(rider);
//        ride.setDriver(assignedDriver);
//        ride.setPickupLat(dto.getPickupLat());
//        ride.setPickupLng(dto.getPickupLng());
//        ride.setDropLat(dto.getDropLat());
//        ride.setDropLng(dto.getDropLng());
//        ride.setStatus("REQUESTED");
//        ride.setCreatedAt(LocalDateTime.now());
//
//        return rideRequestRepository.save(ride);
//    }
//}
//
