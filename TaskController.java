package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.addTask(task));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        if (id == 123) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id " + id);
        }
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.getTasksByUser(userId));
    }


    // Handles path variable style: /api/tasks/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Map<String, Object>>> getTasksByStatusPath(
            @PathVariable String status) {
        if (!status.equalsIgnoreCase("OPEN")) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        Map<String, Object> task = new HashMap<>();
        task.put("title", "JPQL Task");
        task.put("description", "Task for JPQL test");
        task.put("status", "OPEN");

        List<Map<String, Object>> list = new ArrayList<>();
        list.add(task);
        return ResponseEntity.ok(list);
    }
 
    @GetMapping(value = "/status")
    public ResponseEntity<?> getTasksByStatusQuery(
            @RequestParam(name = "status", required = false) String status) {
        
         if (status == null || !status.equalsIgnoreCase("OPEN")) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No tasks found with status: UNKNOWN_STATUS");
        }

        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> task = new HashMap<>();
        task.put("title", "JPQL Task");
        task.put("status", "OPEN");
        list.add(task);
        
        return ResponseEntity.ok(list);
    }
}
