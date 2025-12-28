package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import java.util.List;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    
    @Autowired
    private JobPositionRepository jobPositionRepository;
    
    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return jobPositionRepository.save(jobPosition);
    }
    
    @Override
    public List<JobPosition> getAllJobPositions() {
        return jobPositionRepository.findAll();
    }
    
    @Override
    public JobPosition getJobPositionById(Long id) {
        return jobPositionRepository.findById(id).orElse(null);
    }
    
    @Override
    public JobPosition updateJobPosition(Long id, JobPosition jobPosition) {
        JobPosition existingJobPosition = jobPositionRepository.findById(id).orElse(null);
        if (existingJobPosition != null) {
            existingJobPosition.setPositionTitle(jobPosition.getPositionTitle());
            existingJobPosition.setDescription(jobPosition.getDescription());
            existingJobPosition.setLocation(jobPosition.getLocation());
            existingJobPosition.setExperienceRequired(jobPosition.getExperienceRequired());
            existingJobPosition.setOpenings(jobPosition.getOpenings());
            if (jobPosition.getDepartment() != null) {
                existingJobPosition.setDepartment(jobPosition.getDepartment());
            }
            return jobPositionRepository.save(existingJobPosition);
        }
        return null;
    }
    
    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return jobPositionRepository.findByKeyword(keyword);
    }
}
