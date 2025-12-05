package com.internship.system.service;

import com.internship.system.entity.Submission;
import com.internship.system.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    public Submission saveSubmission(Submission submission) {
        submission.setSubmissionDate(LocalDateTime.now());
        submission.setStatus("SUBMITTED");
        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    public List<Submission> getSubmissionsByInternship(Long internshipId) {
        return submissionRepository.findByInternshipId(internshipId);
    }

    public Submission updateSubmissionStatus(Long id, String status) {
        Submission submission = submissionRepository.findById(id).orElse(null);
        if (submission != null) {
            submission.setStatus(status);
            return submissionRepository.save(submission);
        }
        return null;
    }
}