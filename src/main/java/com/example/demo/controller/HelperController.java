package com.example.demo.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.HelperDTO;
import com.example.demo.DTO.WorkTypeHelperCountDTO;
import com.example.demo.model.Helper;
import com.example.demo.repository.BookingAssignmentRepository;
import com.example.demo.service.BookingService;
import com.example.demo.service.HelperService;

@RestController
@RequestMapping("/helpers")
@CrossOrigin(origins = "http://localhost:3000")

public class HelperController {

    @Autowired
    private HelperService helperService;
    
    @Autowired
    private BookingService bookingservice;
    
    @Autowired
    private BookingAssignmentRepository bookingassignrepository;

    
    
    
    @GetMapping("/nearby")
    public ResponseEntity<List<HelperDTO>> getNearbyHelpers(
            @RequestParam("lat") double lat,
            @RequestParam("lng") double lng,
            @RequestParam("radius") double radius) {

        List<Helper> helpers = helperService.getNearbyHelpers(lat, lng, radius);

        List<HelperDTO> helperDTOs = helpers.stream()
                .map(HelperDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(helperDTOs);
    }

    @PostMapping("/post")
    public Helper addhelper(@RequestBody Helper helper, @RequestParam("workTypeId") Long workTypeId) {
        return helperService.addhelper(helper, workTypeId);
    }

    
    @PostMapping("/{helperId}/status")
    public ResponseEntity<Helper> updateStatus(@PathVariable("helperId") Long helperId, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        Helper updatedHelper = helperService.updateHelperStatus(helperId, status);
        return ResponseEntity.ok(updatedHelper);
    }
    
    
    @GetMapping("/skilledhelpers")
    public List<WorkTypeHelperCountDTO> skilledhelpers() {
    return	helperService.skilledhelpers();
    }
    
}
