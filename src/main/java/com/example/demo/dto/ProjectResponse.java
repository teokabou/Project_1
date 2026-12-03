package com.example.demo.dto;

import com.example.demo.entity.Project;
import java.time.OffsetDateTime;

public record ProjectResponse(
    Integer id,
    String name,
    String description,
    Project.ProjectStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt    
) {
    
}
