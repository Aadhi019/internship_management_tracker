package com.internship.system.service;

import com.internship.system.entity.ProgressLog;
import com.internship.system.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    public List<ProgressLog> getAllProgressLogs() {
        return progressRepository.findAll();
    }

    public ProgressLog saveProgressLog(ProgressLog progressLog) {
        return progressRepository.save(progressLog);
    }

    public ProgressLog getProgressLogById(Long id) {
        return progressRepository.findById(id).orElse(null);
    }

    public void deleteProgressLog(Long id) {
        progressRepository.deleteById(id);
    }
}