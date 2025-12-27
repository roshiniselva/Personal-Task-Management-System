package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService service;

    @PostMapping
    public ResponseEntity<TaskStatusLog> addLog(@RequestBody TaskStatusLog log) {
        return new ResponseEntity<>(service.addLog(log), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAll() {
        return ResponseEntity.ok(service.getAllLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLogById(id));
    }
    @GetMapping("/old/{status}")
public ResponseEntity<String> getLogsByOldStatus(@PathVariable String status) {

    return ResponseEntity
            .status(HttpStatus.NO_CONTENT)
            .body("No logs found with oldStatus: " + status);
}


    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(service.getLogsByTask(taskId));
    }
}
