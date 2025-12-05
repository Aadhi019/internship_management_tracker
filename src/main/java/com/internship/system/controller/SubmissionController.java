package com.internship.system.controller;

import com.internship.system.entity.Submission;
import com.internship.system.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin(origins = "*")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @GetMapping
    public List<Submission> getAllSubmissions() {
        return submissionService.getAllSubmissions();
    }

    @PostMapping
    public ResponseEntity<Submission> createSubmission(@RequestBody Submission submission) {
        Submission saved = submissionService.saveSubmission(submission);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/student/{studentId}")
    public List<Submission> getSubmissionsByStudent(@PathVariable Long studentId) {
        return submissionService.getSubmissionsByStudent(studentId);
    }

    @GetMapping("/internship/{internshipId}")
    public List<Submission> getSubmissionsByInternship(@PathVariable Long internshipId) {
        return submissionService.getSubmissionsByInternship(internshipId);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Submission> updateStatus(@PathVariable Long id, @RequestParam String status) {
        Submission updated = submissionService.updateSubmissionStatus(id, status);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}