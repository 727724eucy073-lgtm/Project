package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {
    
    @Autowired
    private InterviewFeedbackRepository repository;
    
    @Override
    public InterviewFeedback addInterviewFeedback(InterviewFeedback feedback) {
        return repository.save(feedback);
    }
    
    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks() {
        return repository.findAll();
    }
    
    @Override
    public InterviewFeedback getInterviewFeedbackById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback feedback) {
        InterviewFeedback existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setContent(feedback.getContent());
            existing.setIsInternal(feedback.getIsInternal());
            existing.setInterviewRound(feedback.getInterviewRound());
            return repository.save(existing);
        }
        return null;
    }
    
    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long applicationId) {
        return repository.findByJobApplicationApplicationId(applicationId);
    }
}
