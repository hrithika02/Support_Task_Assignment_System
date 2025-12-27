package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogServiceImpl;
import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
    
    @Autowired
    private TaskStatusLogServiceImpl taskStatusLogService;
    
    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog statusLog) {
        TaskStatusLog saved = taskStatusLogService.saveStatusLog(statusLog);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        List<TaskStatusLog> logs = taskStatusLogService.getAllStatusLogs();
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog log = taskStatusLogService.getStatusLogById(id);
        return ResponseEntity.ok(log);
    }
    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByTaskId(taskId);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<String> getStatusLogsByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No logs found with oldStatus: " + oldStatus);
        }
        return ResponseEntity.ok().build();
    }
}
