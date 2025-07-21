package com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate;


import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ScreenDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class ScreenRestTemplate {

    @Autowired
    private RestTemplate restTemplate;

    private static final String SCREEN_SERVICE_BASE_URL = "http://localhost:8082/screen/ListOfScreen"; // Change if different

    public void saveTheScreenValue(List<ScreenDto> screenList) {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    SCREEN_SERVICE_BASE_URL,
                    screenList,
                    String.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Failed to save screen: " + screenList.get(0).getScreenNumber());
            }
    }
}


