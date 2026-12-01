package io.dlrwee.todo.task.repository;

import io.dlrwee.todo.task.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> { }
