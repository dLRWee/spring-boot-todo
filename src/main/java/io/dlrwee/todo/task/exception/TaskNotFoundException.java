package io.dlrwee.todo.task.exception;

import java.util.UUID;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException() {
        super();
    }

    public TaskNotFoundException(UUID id) {
        super(createMessage(id));
    }

    public TaskNotFoundException(Throwable cause) {
        super(cause);
    }

    public TaskNotFoundException(UUID id, Throwable cause) {
        super(createMessage(id), cause);
    }

    private static String createMessage(UUID id) {
        return "Task with id '%s' was not found".formatted(id);
    }
}
