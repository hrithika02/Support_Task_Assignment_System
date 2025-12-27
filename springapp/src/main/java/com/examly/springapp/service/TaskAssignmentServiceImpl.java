package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;
import java.util.List;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {
    
    @Autowired
    private TaskAssignmentRepository taskAssignmentRepository;
    
    @Override
    public TaskAssignment saveTaskAssignment(TaskAssignment taskAssignment) {
        return taskAssignmentRepository.save(taskAssignment);
    }
    
    @Override
    public List<TaskAssignment> getAllTaskAssignments() {
        return taskAssignmentRepository.findAll();
    }
    
    @Override
    public TaskAssignment getTaskAssignmentById(Long id) {
        return taskAssignmentRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<TaskAssignment> getAssignmentsByUserId(Long userId) {
        return taskAssignmentRepository.findByUserId(userId);
    }
}
