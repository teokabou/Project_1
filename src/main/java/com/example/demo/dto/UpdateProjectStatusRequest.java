package com.example.demo.dto;
import com.example.demo.entity.Project;
import jakarta.validation.constraints.NotNull;

public record UpdateProjectStatusRequest(
    @NotNull
    Project.ProjectStatus status
) {}
