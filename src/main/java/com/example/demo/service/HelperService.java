package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.DTO.WorkTypeHelperCountDTO;
import com.example.demo.model.Helper;
import com.example.demo.model.HelperStatus;
import com.example.demo.model.WorkType;
import com.example.demo.repository.HelperRepository;
import com.example.demo.repository.WorkTypeRepository;

@Service
public class HelperService {

    @Autowired
    private HelperRepository helperRepository;
    
    @Autowired
    private WorkTypeRepository worktypeRepository;

    public Helper updateHelperStatus(Long helperId, String statusStr) {
        Helper helper = helperRepository.findById(helperId)
            .orElseThrow(() -> new RuntimeException("Helper not found"));

        HelperStatus status;
        try {
            status = HelperStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + statusStr);
        }

        helper.setStatus(status);
        return helperRepository.save(helper);
    }
    

    private static final double EARTH_RADIUS_METERS = 6371000;
    public List<Helper> getNearbyHelpers(double centerLat, double centerLng, double radiusMeters) {
        double latRadius = Math.toDegrees(radiusMeters / EARTH_RADIUS_METERS);
        double lngRadius = Math.toDegrees(radiusMeters / (EARTH_RADIUS_METERS * Math.cos(Math.toRadians(centerLat))));

        double minLat = centerLat - latRadius;
        double maxLat = centerLat + latRadius;
        double minLng = centerLng - lngRadius;
        double maxLng = centerLng + lngRadius;

        List<Helper> candidates = helperRepository.findByStatusAndLocationInRange(
            HelperStatus.AVAILABLE,
            minLat, maxLat,
            minLng, maxLng
        );

        return candidates.stream()
            .filter(h -> distance(centerLat, centerLng, h.getLatitude(), h.getLongitude()) <= radiusMeters)
            .collect(Collectors.toList());
    }

    public List<WorkTypeHelperCountDTO>  skilledhelpers() {
    return	helperRepository.skilledhelpers();
    }
    
    private double distance(double lat1, double lng1, double lat2, double lng2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_METERS * c;
    }
    
    public Helper addhelper(@RequestBody Helper helper, Long WordTypeId) {
    	WorkType worktype = worktypeRepository.findById(WordTypeId).orElseThrow();
    	
    	helper.setWorkType(worktype);
    	return helperRepository.save(helper);
    }
}
