package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Task;

@Service
public class TaskServiceImpl implements TaskService {

    private List<Task> tasks = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public Task addTask(Task task) {
        task.setId(idCounter++);
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Override
    public Task getTaskById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setStatus(status);
        }
        return task;
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        return tasks.stream()
                .filter(t -> t.getCreatedBy() != null &&
                             t.getCreatedBy().getId().equals(userId))
                .collect(Collectors.toList());
    }
}
