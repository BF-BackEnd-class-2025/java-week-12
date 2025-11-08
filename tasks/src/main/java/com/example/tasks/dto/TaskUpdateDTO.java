package com.example.tasks.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class TaskUpdateDTO
{
    @Size(min = 3, message = "Title must be at least 3 characters")
    private String title;

    @Size(max = 500, message = "Description max 500 characters")
    private String description;

    private LocalDateTime dueAt;

    private Boolean completed;

    // getters/setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDueAt() { return dueAt; }
    public void setDueAt(LocalDateTime dueAt) { this.dueAt = dueAt; }
    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
}
