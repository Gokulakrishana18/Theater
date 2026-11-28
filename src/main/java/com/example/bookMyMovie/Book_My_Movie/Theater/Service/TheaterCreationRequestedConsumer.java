package com.example.bookMyMovie.Book_My_Movie.Theater.Service;


import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ScreenDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.SeatDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.SeatTypeDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Event.TheaterCreatedEvent;
import com.example.bookMyMovie.Book_My_Movie.Theater.Event.TheaterCreationRequestedEvent;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import com.example.bookMyMovie.Book_My_Movie.Theater.Publisher.TheaterEventPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class TheaterCreationRequestedConsumer {

    private final ObjectMapper objectMapper;

    private final TheaterService theaterService;

    private final TheaterEventPublisher eventPublisher;

    @KafkaListener(
            topics = "theater.onboarding.theater-create-requested.v1",
            groupId = "theater-service-group"
    )
    public void consume(String message) {

        try {

            TheaterCreationRequestedEvent event =
                    objectMapper.readValue(
                            message,
                            TheaterCreationRequestedEvent.class
                    );

            UUID eventId = event.eventId();

            log.info(
                    "Received theatre creation event. eventId={}, applicationId={}, applicationNumber={}",
                    event.eventId(),
                    event.applicationId(),
                    event.applicationNumber()
            );

            log.info(
                    "Theatre name={}, location={}, screenCount={}",
                    event.theaterDetails().theaterName(),
                    event.theaterDetails().location(),
                    event.theaterDetails().screens().size()
            );

            TheaterEntity theater = theaterService.createTheTheater(mapToTheaterDto(event), null);
             //After theater creation send back response to onboarding service
            TheaterCreatedEvent theaterCreatedEvent = buildTheaterCreateEvent(event,theater.getId());
            eventPublisher.publishTheaterEvent(theaterCreatedEvent, eventId);


        } catch (Exception exception) {

            log.error(
                    "Failed to process theatre creation event. message={}",
                    message,
                    exception
            );

            throw new IllegalStateException(
                    "Failed to process theatre creation event",
                    exception
            );
        }
    }

    private TheaterDto mapToTheaterDto(
            TheaterCreationRequestedEvent event) {

        var theaterDetails = event.theaterDetails();

        TheaterDto theaterDto = new TheaterDto();

        theaterDto.setTheaterName(theaterDetails.theaterName());
        theaterDto.setLocation(theaterDetails.location());
        theaterDto.setContactNumber(theaterDetails.contactNumber());
        theaterDto.setAddress(theaterDetails.address());

        List<ScreenDto> screenDtos = theaterDetails.screens()
                .stream()
                .map(screen -> {

                    ScreenDto screenDto = new ScreenDto();

                    screenDto.setScreenNumber(screen.screenNumber());

                    var seatConfiguration = screen.seatConfiguration();

                    SeatDto seatDto = new SeatDto();

                    seatDto.setNumberOfRow(
                            seatConfiguration.numberOfRows()
                    );

                    seatDto.setNumberColumn(
                            seatConfiguration.numberOfColumns()
                    );

                    List<SeatTypeDto> seatTypeDtos =
                            seatConfiguration.seatTypes()
                                    .stream()
                                    .map(seatType -> {
                                        SeatTypeDto seatTypeDto =
                                                new SeatTypeDto();

                                        seatTypeDto.setSeatType(
                                                seatType.seatType()
                                        );

                                        seatTypeDto.setNumberOfRow(
                                                seatType.numberOfRows()
                                        );

                                        return seatTypeDto;
                                    })
                                    .toList();

                    seatDto.setSeatTypeDtoSet(seatTypeDtos);

                    screenDto.setSeatDto(seatDto);

                    return screenDto;
                })
                .toList();

        theaterDto.setScreenDto(screenDtos);
        theaterDto.setScreenCount(screenDtos.size());

        // Owner onboarding is handled by User/Auth Service.
        theaterDto.setOwnerDetails(null);

        // Keep the theatre unavailable until onboarding completes.
        theaterDto.setActive(false);

        return theaterDto;
    }

    private TheaterCreatedEvent buildTheaterCreateEvent(TheaterCreationRequestedEvent reqEvent, Long theaterId) {
        return new TheaterCreatedEvent(
                reqEvent.eventId(),
                reqEvent.eventType(),
                reqEvent.eventVersion(),
                reqEvent.applicationId(),
                reqEvent.applicationNumber(),
                reqEvent.correlationId(),
                theaterId,
                LocalDateTime.now()

        );

    }
}