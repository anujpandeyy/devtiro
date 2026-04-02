package com.anuj.task.mapper;

import com.anuj.task.domain.CreateTaskRequest;
import com.anuj.task.domain.UpdateTaskRequest;
import com.anuj.task.domain.dto.CreateTaskRequestDto;
import com.anuj.task.domain.dto.TaskDto;
import com.anuj.task.domain.dto.UpdateTaskRequestDto;
import com.anuj.task.domain.entity.Task;

public interface TaskMapper {
    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);
    TaskDto toDto(Task task);
}
