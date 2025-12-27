package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.TaskStatusLog;

public interface TaskStatusLogService {

    TaskStatusLog addLog(TaskStatusLog log);
    List<TaskStatusLog> getAllLogs();
    TaskStatusLog getLogById(Long id);
    List<TaskStatusLog> getLogsByTask(Long taskId);
}
