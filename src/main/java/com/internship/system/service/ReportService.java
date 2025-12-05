package com.internship.system.service;

import com.internship.system.entity.Report;
import com.internship.system.repository.ReportRepository;
import com.internship.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;
    
    @Autowired
    private UserRepository userRepository;

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Report generateStudentReport(Long userId) {
        Report report = new Report();
        report.setTitle("Student Performance Report");
        report.setType("STUDENT_REPORT");
        report.setContent("Generated student performance data...");
        report.setGeneratedDate(LocalDateTime.now());
        report.setGeneratedBy(userRepository.findById(userId).orElse(null));
        return reportRepository.save(report);
    }

    public Report generateInternshipReport(Long userId) {
        Report report = new Report();
        report.setTitle("Internship Overview Report");
        report.setType("INTERNSHIP_REPORT");
        report.setContent("Generated internship overview data...");
        report.setGeneratedDate(LocalDateTime.now());
        report.setGeneratedBy(userRepository.findById(userId).orElse(null));
        return reportRepository.save(report);
    }

    public Report generateEvaluationReport(Long userId) {
        Report report = new Report();
        report.setTitle("Evaluation Summary Report");
        report.setType("EVALUATION_REPORT");
        report.setContent("Generated evaluation summary data...");
        report.setGeneratedDate(LocalDateTime.now());
        report.setGeneratedBy(userRepository.findById(userId).orElse(null));
        return reportRepository.save(report);
    }

    public Report getReportById(Long id) {
        return reportRepository.findById(id).orElse(null);
    }
}