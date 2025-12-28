package com.examly.springapp.controller;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
    
    @Autowired
    private InterviewFeedbackService service;
    
    @PostMapping
    public ResponseEntity<InterviewFeedback> addInterviewFeedback(@RequestBody InterviewFeedback feedback) {
        InterviewFeedback created = service.addInterviewFeedback(feedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        List<InterviewFeedback> feedbacks = service.getAllInterviewFeedbacks();
        return ResponseEntity.ok(feedbacks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id) {
        InterviewFeedback feedback = service.getInterviewFeedbackById(id);
        return ResponseEntity.ok(feedback);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long id, @RequestBody InterviewFeedback feedback) {
        InterviewFeedback updated = service.updateInterviewFeedback(id, feedback);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
        List<InterviewFeedback> feedbacks = service.getFeedbacksByJobApplication(applicationId);
        return ResponseEntity.ok(feedbacks);
    }
}
