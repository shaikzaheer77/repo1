package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Applicant;
import com.example.demo.service.ApplicantService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;
	@PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        applicantService.saveStudentsFromExcel(file);
        return "File uploaded and data saved.";
    }
    @GetMapping("/search/{hallticketNo}")
    public Optional<Applicant> searchByHallticketNo(@PathVariable("hallticketNo") Long hallticketNo) {
		return applicantService.getApplicantsByHallticketNo(hallticketNo);
    }
    
    @GetMapping("/all")
    public List<Applicant> getAllApplicants(){
    	return applicantService.getAllApplicants();
    }
    
    
    @PutMapping("/updatebyhallticket/{hallticketNo}")
    public Applicant updateApplicantByHallticketNo(
            @PathVariable("hallticketNo") Long hallticketNo,
            @RequestBody Applicant updatedApplicant) {

        return applicantService.updateApplicantByHallticketNo(hallticketNo, updatedApplicant);
    }

    
    @PostMapping("/post")
    public String upload(@RequestParam("file") MultipartFile file) {
        applicantService.saveOrUpdateApplicants(file);
        return "Applicants updated Successfully.";
    }
    
    @DeleteMapping("/delete/{hallticketNo}")
    public void deleteApplicantByHallticketNo(@PathVariable("hallticketNo") Long hallticketNo) {
    	applicantService.deleteApplicantByHallticketNo(hallticketNo);
    }
}


