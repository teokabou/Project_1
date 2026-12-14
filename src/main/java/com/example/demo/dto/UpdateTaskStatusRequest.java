package com.example.demo.dto;

import com.example.demo.entity.Task;
import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
    @NotNull 
    Task.TaskStatus status
) {}
