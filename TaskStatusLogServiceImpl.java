package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskStatusLog;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

    private List<TaskStatusLog> logs = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public TaskStatusLog addLog(TaskStatusLog log) {
        log.setId(idCounter++);
        logs.add(log);
        return log;
    }

    @Override
    public List<TaskStatusLog> getAllLogs() {
        return logs;
    }

    @Override
    public TaskStatusLog getLogById(Long id) {
        return logs.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        return logs.stream()
                .filter(l -> l.getTask().getId().equals(taskId))
                .collect(Collectors.toList());
    }
}
