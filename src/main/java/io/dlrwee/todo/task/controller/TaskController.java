package io.dlrwee.todo.task.controller;

import io.dlrwee.todo.task.dto.CreateTaskRequest;
import io.dlrwee.todo.task.dto.TaskResponse;
import io.dlrwee.todo.task.dto.UpdateTaskRequest;
import io.dlrwee.todo.task.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/tasks")
public class TaskController {

    private final TaskService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
        return service.createTask(request);
    }

    @GetMapping
    public List<TaskResponse> getAllTasks(@SortDefault(sort = "created", direction = Sort.Direction.DESC) Sort sort) {
        return service.getAllTasks(sort);
    }

    @GetMapping(path = "/{id}")
    public TaskResponse getTask(@PathVariable UUID id) {
        return service.getTask(id);
    }

    @PutMapping(path = "/{id}")
    public TaskResponse updateTask(@PathVariable UUID id, @Valid @RequestBody UpdateTaskRequest request) {
        return service.updateTask(id, request);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable UUID id) {
        service.deleteTask(id);
    }
}
