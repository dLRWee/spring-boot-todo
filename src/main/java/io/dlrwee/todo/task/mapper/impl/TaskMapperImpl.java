package io.dlrwee.todo.task.mapper.impl;

import io.dlrwee.todo.task.dto.CreateTaskRequest;
import io.dlrwee.todo.task.dto.TaskResponse;
import io.dlrwee.todo.task.dto.UpdateTaskRequest;
import io.dlrwee.todo.task.entity.Task;
import io.dlrwee.todo.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public TaskResponse toDto(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .status(task.getStatus())
                .content(task.getContent())
                .dueDate(task.getDueDate())
                .updated(task.getUpdated())
                .created(task.getCreated())
                .build();
    }

    @Override
    public Task fromDto(CreateTaskRequest request) {
        return Task.builder()
                .title(request.title())
                .status(request.status())
                .content(request.content())
                .dueDate(request.dueDate())
                .build();
    }

    @Override
    public void updateEntity(Task task, UpdateTaskRequest request) {
        task.setTitle(request.title());
        task.setStatus(request.status());
        task.setContent(request.content());
        task.setDueDate(request.dueDate());
    }
}
