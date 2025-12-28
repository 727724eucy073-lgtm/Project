package com.examly.springapp.controller;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {
    
    @Autowired
    private JobApplicationService service;
    
    @PostMapping
    public ResponseEntity<?> createJobApplication(@RequestBody(required = false) JobApplication application) {
        if (application == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        JobApplication created = service.addJobApplication(application);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> applications = service.getAllJobApplications();
        if (applications.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getJobApplicationById(@PathVariable Long id) {
        JobApplication application = service.getJobApplicationById(id);
        if (application == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
        }
        return ResponseEntity.ok(application);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication application) {
        JobApplication updated = service.updateJobApplication(id, application);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJobApplication(@PathVariable Long id) {
        service.deleteJobApplication(id);
        return ResponseEntity.ok().build();
    }
}
