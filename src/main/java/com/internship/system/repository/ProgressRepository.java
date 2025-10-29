package com.internship.system.repository;

import com.internship.system.entity.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressRepository extends JpaRepository<ProgressLog, Long> {
}
