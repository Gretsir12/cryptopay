package ru.tgtmarket.demo.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto(
    String message,
    LocalDateTime timestamp
) {}