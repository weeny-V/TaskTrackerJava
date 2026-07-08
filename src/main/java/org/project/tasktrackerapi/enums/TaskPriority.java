package org.project.tasktrackerapi.enums;

import lombok.Getter;

@Getter
public enum TaskPriority {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low");

    private final String displayName;

    TaskPriority(String displayName) {
        this.displayName = displayName;
    }
}
