package com.internship.system.controller;

import com.internship.system.entity.ProgressLog;
import com.internship.system.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {

    @Autowired
    private ProgressService progressService;

    @GetMapping
    public List<ProgressLog> getAllProgressLogs() {
        return progressService.getAllProgressLogs();
    }

    @PostMapping
    public ProgressLog createProgressLog(@RequestBody ProgressLog progressLog) {
        return progressService.saveProgressLog(progressLog);
    }

    @GetMapping("/{id}")
    public ProgressLog getProgressLog(@PathVariable Long id) {
        return progressService.getProgressLogById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProgressLog(@PathVariable Long id) {
        progressService.deleteProgressLog(id);
    }
}