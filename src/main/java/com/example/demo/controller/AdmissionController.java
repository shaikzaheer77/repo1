package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Admission;
import com.example.demo.model.AdmissionResponse;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.AdmissionRepository;
import com.example.demo.service.AdmissionService;
import com.example.demo.service.WorkflowService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/admission")
public class AdmissionController {

    @Autowired
    private AdmissionService admissionService;
    
    @Autowired
    private AdmissionRepository admissionrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
// @PostMapping("/create")
// public Admission createadmission(@RequestBody Admission admission) {
//    return admissionService.createadmission(admission);
// }
 
 @PostMapping("/create")
 public ResponseEntity<AdmissionResponse> createAdmission(@RequestBody Admission admission) {
     WorkflowInstance workflowInstance = workflowService.startWorkflow(1L);
     workflowService.completeCurrentStep(workflowInstance);

     Admission savedAdmission = admissionrepository.save(admission);
     AdmissionResponse response = new AdmissionResponse(workflowInstance.getId(), savedAdmission);

     return ResponseEntity.status(HttpStatus.CREATED).body(response);
 }

 
 @GetMapping
 public List<Admission> getAllAdmission() {
     return admissionService.getAllAdmission();
 }
 
 @GetMapping("/{id}")
 public Optional<Admission> getAdmissionById(@PathVariable("id") Long id) {
     return admissionService.getAdmissionById(id);
 }
 
 @PutMapping("/{id}")
 public Admission update(@PathVariable("id") Long id, @RequestBody Admission admission) {
		return admissionService.update(admission);
 }
 
 @DeleteMapping("/{id}")
 public void deleteAdmission(@PathVariable("id") Long id) {
	 admissionService.deleteid(id);
 }
}
