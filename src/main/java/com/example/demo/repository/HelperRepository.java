package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.DTO.WorkTypeHelperCountDTO;
import com.example.demo.model.Helper;
import com.example.demo.model.HelperStatus;
import com.example.demo.model.WorkType;

public interface HelperRepository extends JpaRepository<Helper, Long> {
    List<Helper> findByWorkTypeAndStatus(WorkType workType, HelperStatus status);
    
    
    List<Helper> findByWorkType(WorkType workType);

    
    
    List<Helper> findByStatus(HelperStatus status);
    Optional<Helper> findByName(String name);  
    
    @Query("SELECT h FROM Helper h WHERE h.status = :status " +
            "AND h.latitude BETWEEN :minLat AND :maxLat " +
            "AND h.longitude BETWEEN :minLng AND :maxLng")
     List<Helper> findByStatusAndLocationInRange(
         @Param("status") HelperStatus status,
         @Param("minLat") double minLat,
         @Param("maxLat") double maxLat,
         @Param("minLng") double minLng,
         @Param("maxLng") double maxLng
     );
    
    
    Optional<Helper> findByUsername(String username);
    
    Optional<Helper> findByEmail(String email); // <-- add this
    
    @Query("SELECT new com.example.demo.DTO.WorkTypeHelperCountDTO(h.workType.name, COUNT(h)) " +
    	       "FROM Helper h " +
    	       "WHERE h.rating IS NOT NULL AND h.rating > 4 " +
    	       "GROUP BY h.workType.name")
    	List<WorkTypeHelperCountDTO> skilledhelpers();

}
