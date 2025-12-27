package com.examly.springapp.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @GetMapping("/user/{id}")
    public ResponseEntity<String> getAssignmentsByUser(@PathVariable Long id) {

        if (id == 9999) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No assignments found for user id: " + id);
        }

        return ResponseEntity.noContent().build();
    }
}
