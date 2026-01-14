package com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate;


import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ScreenDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ScreenResponse;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ShowTimeResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
@Slf4j
public class ScreenRestTemplate {

    @Autowired
    private RestTemplate restTemplate;

    private static final String SCREEN_SERVICE_BASE_URL = "http://api-gateway:9090/screen/ListOfScreen";

    private static final String SCREEN_SERVICE_URL = "http://api-gateway:9090/screen";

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

    public List<ScreenDto> retrieveScreenForMovie(Long movieId,Long theaterId) {
        String url = SCREEN_SERVICE_URL + "/theater/" + theaterId + "/movie/" + movieId;

        ResponseEntity<List<ScreenDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ScreenDto>>() {}
        );

        return response.getBody();
    }

    public ScreenResponse retrieveTheaterByMovieId(Long movieId){
        String url = SCREEN_SERVICE_URL +  "/movie/" + movieId;
        log.info("url:{}",url);
        ResponseEntity<ScreenResponse> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                 ScreenResponse.class
        );

        return response.getBody();
    }
    }



