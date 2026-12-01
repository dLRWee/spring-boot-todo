package io.dlrwee.todo.task.service;

import io.dlrwee.todo.task.dto.CreateTaskRequest;
import io.dlrwee.todo.task.dto.TaskResponse;
import io.dlrwee.todo.task.dto.UpdateTaskRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    TaskResponse createTask(CreateTaskRequest request);
    List<TaskResponse> getAllTasks(Sort sort);
    TaskResponse getTask(UUID id);
    TaskResponse updateTask(UUID id, UpdateTaskRequest request);
    void deleteTask(UUID id);
}
