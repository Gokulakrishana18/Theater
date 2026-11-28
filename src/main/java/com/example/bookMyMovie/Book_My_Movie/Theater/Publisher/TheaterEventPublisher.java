package com.example.bookMyMovie.Book_My_Movie.Theater.Publisher;

import com.example.bookMyMovie.Book_My_Movie.Theater.Event.TheaterCreatedEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
@Slf4j
@RequiredArgsConstructor
public class TheaterEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper;

    public void publishTheaterEvent(TheaterCreatedEvent event, UUID eventId) throws ExecutionException, InterruptedException, TimeoutException, JsonProcessingException {
       String eventJson = objectMapper.writeValueAsString(event);

        kafkaTemplate.send(
               "theater.onboarding.theater-created.v1",
                eventId.toString(),
                eventJson
        ).get(10, TimeUnit.SECONDS);
    }
}
