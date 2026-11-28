package com.example.bookMyMovie.Book_My_Movie.Theater.Event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record TheaterCreationRequestedEvent(
        UUID eventId,
        String eventType,
        int eventVersion,
        Long applicationId,
        String applicationNumber,
        String correlationId,
        LocalDateTime requestedAt,
        TheaterDetailsPayload theaterDetails
) {

    public record TheaterDetailsPayload(
            String theaterName,
            String location,
            String contactNumber,
            String address,
            List<ScreenPayload> screens
    ) {}

    public record ScreenPayload(
            String screenNumber,
            SeatConfigurationPayload seatConfiguration
    ) {}

    public record SeatConfigurationPayload(
            Integer numberOfRows,
            Integer numberOfColumns,
            List<SeatTypePayload> seatTypes
    ) {}

    public record SeatTypePayload(
            String seatType,
            Integer numberOfRows
    ) {}
}