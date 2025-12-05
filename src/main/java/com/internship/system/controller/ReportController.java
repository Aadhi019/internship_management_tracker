package com.internship.system.controller;

import com.internship.system.entity.Report;
import com.internship.system.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping
    public List<Report> getAllReports() {
        return reportService.getAllReports();
    }

    @PostMapping("/student")
    public ResponseEntity<Report> generateStudentReport(@RequestParam Long userId) {
        Report report = reportService.generateStudentReport(userId);
        return ResponseEntity.ok(report);
    }

    @PostMapping("/internship")
    public ResponseEntity<Report> generateInternshipReport(@RequestParam Long userId) {
        Report report = reportService.generateInternshipReport(userId);
        return ResponseEntity.ok(report);
    }

    @PostMapping("/evaluation")
    public ResponseEntity<Report> generateEvaluationReport(@RequestParam Long userId) {
        Report report = reportService.generateEvaluationReport(userId);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Report> getReport(@PathVariable Long id) {
        Report report = reportService.getReportById(id);
        return report != null ? ResponseEntity.ok(report) : ResponseEntity.notFound().build();
    }
}