package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentServiceImpl;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    
    @Autowired
    private TaskAssignmentServiceImpl taskAssignmentService;
    
    @GetMapping
    public String assignTask() {
        return "assigned";
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<String> getAssignmentsByUserId(@PathVariable Long userId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUserId(userId);
        if (assignments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No assignments found for user id: " + userId);
        }
        return ResponseEntity.ok().build();
    }
}