package com.example.entity;

import java.util.Date;

public class Question {
    private Integer id;
    private Integer userId;
    private String title;
    private String content;
    private Date createdAt;

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    // toString() 方法（可选）
    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", user_id=" + userId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", created_at=" + createdAt +
                '}';
    }
}