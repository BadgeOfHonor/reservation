package ru.QualityBadge.beginJava.web;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorResponseDto(
        String message,
        String detailedMessage,
        LocalDateTime errorTime
) {
}
