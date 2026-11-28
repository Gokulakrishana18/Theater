package com.example.bookMyMovie.Book_My_Movie.Theater.Event;

import java.time.LocalDateTime;
import java.util.UUID;

public record TheaterCreatedEvent(
        UUID eventId,
        String eventType,
        int eventVersion,
        Long applicationId,
        String applicationNumber,
        String correlationId,
        Long theaterId,
        LocalDateTime createdAt
) {
}
