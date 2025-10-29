package com.internship.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.internship.system.entity.Internship;

public interface InternshipRepository extends JpaRepository<Internship, Long> {
}
