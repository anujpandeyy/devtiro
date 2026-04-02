package com.anuj.task.domain;

import com.anuj.task.domain.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(String title,
                                String description,
                                LocalDate dueDate,
                                TaskPriority priority) {
}
