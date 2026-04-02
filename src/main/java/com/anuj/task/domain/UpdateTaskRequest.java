package com.anuj.task.domain;

import com.anuj.task.domain.entity.TaskPriority;
import com.anuj.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(String title,
                                String description,
                                LocalDate dueDate,
                                TaskStatus status,
                                TaskPriority priority) {
}
