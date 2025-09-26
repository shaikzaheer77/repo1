package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

	
	@Query("SELECT d FROM Doctor d WHERE LOWER(d.doctorName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Doctor> searchByName(@Param("keyword") String keyword);


	

}
