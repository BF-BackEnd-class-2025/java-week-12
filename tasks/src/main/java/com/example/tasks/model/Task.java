package com.example.tasks.model;

import jakarta.persistence.*;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task
{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable=false)
    private String title;

    @Setter
    private String description;

    @Setter
    private LocalDateTime dueAt;

    @Setter
    @Column(nullable=false)
    private boolean completed = false;

    @Setter
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    // getters/setters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getDueAt() { return dueAt; }
    public boolean isCompleted() { return completed; }
    public User getOwner() { return owner; }
}
