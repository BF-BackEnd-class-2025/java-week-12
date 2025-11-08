package com.example.tasks.service;

import com.example.tasks.dto.*;
import com.example.tasks.exception.ResourceNotFoundException;
import com.example.tasks.model.Task;
import com.example.tasks.model.User;
import com.example.tasks.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService
{

    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo)
    {
        this.taskRepo = taskRepo;
    }

    public List<TaskResponseDTO> list(User owner)
    {
        return taskRepo.findByOwnerOrderByDueAtAscIdAsc(owner)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public TaskResponseDTO create(User owner, TaskCreateDTO dto)
    {
        Task t = new Task();
        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        if (dto.getDueAt() != null && dto.getDueAt().isBefore(LocalDateTime.now()))
        {
            throw new IllegalArgumentException("dueAt must be in the future");
        }
        t.setDueAt(dto.getDueAt());
        t.setOwner(owner);
        return toDTO(taskRepo.save(t));
    }

    public TaskResponseDTO update(User owner, Long id, TaskUpdateDTO dto)
    {
        Task t = taskRepo.findByIdAndOwner(id, owner)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if (dto.getTitle() != null) t.setTitle(dto.getTitle());
        if (dto.getDescription() != null) t.setDescription(dto.getDescription());
        if (dto.getDueAt() != null) {
            if (dto.getDueAt().isBefore(LocalDateTime.now()))
            {
                throw new IllegalArgumentException("dueAt must be in the future");
            }
            t.setDueAt(dto.getDueAt());
        }
        if (dto.getCompleted() != null) t.setCompleted(dto.getCompleted());
        return toDTO(taskRepo.save(t));
    }

    public void delete(User owner, Long id)
    {
        Task t = taskRepo.findByIdAndOwner(id, owner)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        taskRepo.delete(t);
    }

    private TaskResponseDTO toDTO(Task t)
    {
        return new TaskResponseDTO(t.getId(), t.getTitle(), t.getDescription(), t.getDueAt(), t.isCompleted());
    }
}
