package org.project.tasktrackerapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.project.tasktrackerapi.enums.TaskPriority;
import org.project.tasktrackerapi.enums.TaskStatus;

public record TaskCreateRequest(
        @NotBlank String title,
        String description,
        @NotNull TaskStatus status,
        @NotNull TaskPriority priority,
        @NotNull Long userId
        ) {
}
