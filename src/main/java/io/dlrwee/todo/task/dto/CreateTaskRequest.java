package io.dlrwee.todo.task.dto;

import io.dlrwee.todo.task.entity.Task;
import io.dlrwee.todo.task.entity.TaskStatus;
import jakarta.validation.constraints.*;

import java.time.Instant;

public record CreateTaskRequest(

        @NotBlank
        @Size(max = Task.TITLE_MAX_LENGTH)
        String title,

        @NotNull
        TaskStatus status,

        String content,

        Instant dueDate
) {

    public CreateTaskRequest {
        if (title != null) {
            title = title.trim();
        }

        if (content != null) {
            content = content.isBlank() ? null : content.trim();
        }
    }
}
