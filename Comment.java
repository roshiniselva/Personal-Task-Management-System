package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Comment {
@Id
private Long commentId;
private String content;
private Date createdDate;
private Long taskId;
private Long userId;
public Comment(){

}
public Comment(Long commentId, String content, Date createdDate, Long taskId, Long userId) {
    this.commentId = commentId;
    this.content = content;
    this.createdDate = createdDate;
    this.taskId = taskId;
    this.userId = userId;
}
public Long getCommentId() {
    return commentId;
}
public void setCommentId(Long commentId) {
    this.commentId = commentId;
}
public String getContent() {
    return content;
}
public void setContent(String content) {
    this.content = content;
}
public Date getCreatedDate() {
    return createdDate;
}
public void setCreatedDate(Date createdDate) {
    this.createdDate = createdDate;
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