package com.internship.system.service;

import com.internship.system.entity.Internship;
import com.internship.system.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class InternshipService {

    @Autowired
    private InternshipRepository internshipRepository;

    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    public Internship saveInternship(Internship internship) {
        return internshipRepository.save(internship);
    }

    public Internship getInternshipById(Long id) {
        return internshipRepository.findById(id).orElse(null);
    }

    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }

    public Internship allocateInternship(Long internshipId, Long studentId, Long mentorId, LocalDate startDate, LocalDate endDate) {
        Internship internship = getInternshipById(internshipId);
        if (internship != null) {
            internship.setStartDate(startDate);
            internship.setEndDate(endDate);
            internship.setStatus("ALLOCATED");
            return saveInternship(internship);
        }
        return null;
    }

    public Internship updateInternshipStatus(Long id, String status) {
        Internship internship = getInternshipById(id);
        if (internship != null) {
            internship.setStatus(status);
            return saveInternship(internship);
        }
        return null;
    }
}