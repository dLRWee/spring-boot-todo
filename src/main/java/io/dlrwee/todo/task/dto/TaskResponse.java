package io.dlrwee.todo.task.dto;

import io.dlrwee.todo.task.entity.TaskStatus;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record TaskResponse(

        UUID id,
        String title,
        TaskStatus status,
        String content,
        Instant dueDate,
        Instant updated,
        Instant created
) { }
