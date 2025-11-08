package com.example.tasks.dto;

import java.time.LocalDateTime;

public class TaskResponseDTO
{
    private Long id;
    private String title;
    private String description;
    private LocalDateTime dueAt;
    private boolean completed;

    public TaskResponseDTO(Long id, String title, String description, LocalDateTime dueAt, boolean completed)
    {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueAt = dueAt;
        this.completed = completed;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getDueAt() { return dueAt; }
    public boolean isCompleted() { return completed; }
}
