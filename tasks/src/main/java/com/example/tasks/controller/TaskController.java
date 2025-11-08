package com.example.tasks.controller;

import com.example.tasks.dto.*;
import com.example.tasks.model.User;
import com.example.tasks.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController
{

    private final TaskService tasks;

    public TaskController(TaskService tasks)
    {
        this.tasks = tasks;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> list(@AuthenticationPrincipal User currentUser)
    {
        return ResponseEntity.ok(tasks.list(currentUser));
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(
        @AuthenticationPrincipal User currentUser,
        @Valid @RequestBody TaskCreateDTO dto)
    {
        TaskResponseDTO created = tasks.create(currentUser, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(
        @AuthenticationPrincipal User currentUser,
        @PathVariable Long id,
        @Valid @RequestBody TaskUpdateDTO dto)
    {
        return ResponseEntity.ok(tasks.update(currentUser, id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
        @AuthenticationPrincipal User currentUser,
        @PathVariable Long id)
    {
        tasks.delete(currentUser, id);
        return ResponseEntity.noContent().build();
    }
}
