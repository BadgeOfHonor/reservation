package ru.QualityBadge.beginJava.availability;
public record CheckAvailabilityResponse(
        String message,
        AvailabilityStatus status
) {
}
