package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    
    @Autowired
    private JobApplicationRepository repository;
    
    @Override
    public JobApplication addJobApplication(JobApplication application) {
        return repository.save(application);
    }
    
    @Override
    public List<JobApplication> getAllJobApplications() {
        return repository.findAll();
    }
    
    @Override
    public JobApplication getJobApplicationById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public JobApplication updateJobApplication(Long id, JobApplication application) {
        JobApplication existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCoverLetter(application.getCoverLetter());
            existing.setResumeUrl(application.getResumeUrl());
            existing.setStatus(application.getStatus());
            existing.setPriority(application.getPriority());
            return repository.save(existing);
        }
        return null;
    }
    
    @Override
    public void deleteJobApplication(Long id) {
        repository.deleteById(id);
    }
}
