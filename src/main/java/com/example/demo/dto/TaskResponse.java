package com.example.demo.dto;

import java.time.OffsetDateTime;
import com.example.demo.entity.Task;

public record TaskResponse(
    Integer id,
    String name,
    String description,
    Integer projectId,
    Task.TaskStatus status,
    OffsetDateTime createdAt, 
    OffsetDateTime updatedAt 
) {}
