package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;

public interface TaskAssignmentService {
    TaskAssignment saveTaskAssignment(TaskAssignment taskAssignment);
    List<TaskAssignment> getAllTaskAssignments();
    TaskAssignment getTaskAssignmentById(Long id);
    List<TaskAssignment> getAssignmentsByUserId(Long userId);
}
