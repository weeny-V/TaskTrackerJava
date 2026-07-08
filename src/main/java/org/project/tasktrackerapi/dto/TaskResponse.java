package org.project.tasktrackerapi.dto;

import org.project.tasktrackerapi.enums.TaskPriority;
import org.project.tasktrackerapi.enums.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        Long userId,
        LocalDateTime createdAt
) {}
