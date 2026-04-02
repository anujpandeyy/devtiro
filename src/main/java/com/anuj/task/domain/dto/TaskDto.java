package com.anuj.task.domain.dto;

import com.anuj.task.domain.entity.TaskPriority;
import com.anuj.task.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status
) {

}
