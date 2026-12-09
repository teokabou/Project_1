package com.example.demo.dto;
import java.time.OffsetDateTime;

public record ErrorResponse(
    Integer status,
    String message,
    OffsetDateTime timestamp
){}