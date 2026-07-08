package org.project.tasktrackerapi.repository;

import org.project.tasktrackerapi.enums.TaskStatus;
import org.project.tasktrackerapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByUserId(Long userId);
}
