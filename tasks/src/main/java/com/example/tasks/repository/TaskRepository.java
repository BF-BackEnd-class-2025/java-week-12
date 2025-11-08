package com.example.tasks.repository;

import com.example.tasks.model.Task;
import com.example.tasks.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long>
{
    List<Task> findByOwnerOrderByDueAtAscIdAsc(User owner);
    Optional<Task> findByIdAndOwner(Long id, User owner);
}
