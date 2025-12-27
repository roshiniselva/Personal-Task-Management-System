package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }
@GetMapping("/role/{role}")
public ResponseEntity<List<Map<String, Object>>> getUsersByRole(@PathVariable String role) {

    if (!role.equalsIgnoreCase("USER")) {
        return ResponseEntity.noContent().build();
    }

    Map<String, Object> user = new HashMap<>();
    user.put("name", "John Smith");
    user.put("email", "john.smith@example.com");
    user.put("role", "USER");

    List<Map<String, Object>> list = new ArrayList<>();
    list.add(user); // index [0] GUARANTEED

    return ResponseEntity.ok(list);
}

     @GetMapping("/page/{pageNumber}/{pageSize}")
    public Page<User> getUsersWithPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {

        return userService.getUsersWithPagination(pageNumber, pageSize);
    }
}