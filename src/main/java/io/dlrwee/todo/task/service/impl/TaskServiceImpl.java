package io.dlrwee.todo.task.service.impl;

import io.dlrwee.todo.task.dto.CreateTaskRequest;
import io.dlrwee.todo.task.dto.TaskResponse;
import io.dlrwee.todo.task.dto.UpdateTaskRequest;
import io.dlrwee.todo.task.entity.Task;
import io.dlrwee.todo.task.exception.TaskNotFoundException;
import io.dlrwee.todo.task.mapper.TaskMapper;
import io.dlrwee.todo.task.repository.TaskRepository;
import io.dlrwee.todo.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    @Override
    @Transactional
    public TaskResponse createTask(CreateTaskRequest request) {
        Task created = mapper.fromDto(request);
        Task saved = repository.saveAndFlush(created);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(Sort sort) {
        return repository.findAll(sort).stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse getTask(UUID id) {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Override
    @Transactional
    public TaskResponse updateTask(UUID id, UpdateTaskRequest request) {
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        mapper.updateEntity(task, request);
        Task saved = repository.saveAndFlush(task);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void deleteTask(UUID id) {
        repository.deleteById(id);
    }
}
