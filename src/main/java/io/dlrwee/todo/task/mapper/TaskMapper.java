package io.dlrwee.todo.task.mapper;

import io.dlrwee.todo.task.dto.CreateTaskRequest;
import io.dlrwee.todo.task.dto.TaskResponse;
import io.dlrwee.todo.task.dto.UpdateTaskRequest;
import io.dlrwee.todo.task.entity.Task;

public interface TaskMapper {

    TaskResponse toDto(Task task);
    Task fromDto(CreateTaskRequest request);
    void updateEntity(Task task, UpdateTaskRequest request);
}
