package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TaskAssignment {
@Id
private Long assignmentId;
private Long taskId;
private Long userId;
public TaskAssignment() {
}
public TaskAssignment(Long assignmentId, Long taskId, Long userId) {
    this.assignmentId = assignmentId;
    this.taskId = taskId;
    this.userId = userId;
}
public Long getAssignmentId() {
    return assignmentId;
}
public void setAssignmentId(Long assignmentId) {
    this.assignmentId = assignmentId;
}
public Long getTaskId() {
    return taskId;
}
public void setTaskId(Long taskId) {
    this.taskId = taskId;
}
public Long getUserId() {
    return userId;
}
public void setUserId(Long userId) {
    this.userId = userId;
}

}