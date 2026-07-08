package org.project.tasktrackerapi.service;

import lombok.RequiredArgsConstructor;
import org.project.tasktrackerapi.dto.TaskCreateRequest;
import org.project.tasktrackerapi.dto.TaskResponse;
import org.project.tasktrackerapi.dto.TaskUpdateRequest;
import org.project.tasktrackerapi.enums.TaskStatus;
import org.project.tasktrackerapi.exception.NotFoundException;
import org.project.tasktrackerapi.model.Task;
import org.project.tasktrackerapi.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final NotificationService notificationService;

    public TaskResponse addTask(TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setStatus(request.status());
        task.setUserId(request.userId());
        Task savedTask = taskRepository.save(task);

        notificationService.sendTaskCreatedNotification(
                savedTask.getUserId(),
                savedTask.getTitle()
        );
        return toResponse(savedTask);
    }

    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TaskResponse getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Task not found"));
    }

    public List<TaskResponse> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<TaskResponse> getTasksByUserId(Long userId) {
        return taskRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found"));
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setStatus(request.status());
        task.setUserId(request.userId());
        return toResponse(taskRepository.save(task));
    }

    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new NotFoundException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getUserId(),
                task.getCreatedAt()
        );
    }
}
