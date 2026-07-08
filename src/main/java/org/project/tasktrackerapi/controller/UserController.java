package org.project.tasktrackerapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.project.tasktrackerapi.dto.TaskResponse;
import org.project.tasktrackerapi.dto.UserCreateRequest;
import org.project.tasktrackerapi.dto.UserResponse;
import org.project.tasktrackerapi.service.TaskService;
import org.project.tasktrackerapi.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody UserCreateRequest request) {
        return userService.create(request);
    }

    @GetMapping
    public List<UserResponse> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/{id}/tasks")
    public List<TaskResponse> findTasksByUserId(@PathVariable Long id) {
        userService.findById(id);
        return taskService.getTasksByUserId(id);
    }
}
