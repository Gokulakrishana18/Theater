package com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate;

import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.CreateOwnerResponse;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.OwnerDetailsDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class UserServiceRestTemplate {

    @Autowired
    private RestTemplate restTemplate;

    private static String OWNER_CREATION_API = "http://localhost:9091/admin/users/create-owner";
    private static String USER_FETCHING_THEATER_API = "http://localhost:9091/internal/users/userId/";

    public void createOwner(OwnerDetailsDto ownerDetailsDto, String token) {

        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.AUTHORIZATION,token);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<OwnerDetailsDto> entity = new HttpEntity<>(ownerDetailsDto,headers);

        ResponseEntity<CreateOwnerResponse> ownerResponse = restTemplate.exchange(
                OWNER_CREATION_API,
                HttpMethod.POST,
                entity,
                CreateOwnerResponse.class);
        if (!ownerResponse.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Failed to create Owner: " + ownerDetailsDto.getUserEmail());
        }
        log.info("Owner creation Completed");
    }

    public List<Long> fetchTheaterId(Long userId){

        String url = USER_FETCHING_THEATER_API+userId;
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        HttpEntity<Void> requestBody = new HttpEntity<>(headers);
log.info("==Fetching api start===");
        ResponseEntity<List<Long>> theaterList = restTemplate.exchange(
                url,
                HttpMethod.GET,
                requestBody,
                new ParameterizedTypeReference<List<Long>>() {}
        );
        if(!theaterList.getStatusCode().is2xxSuccessful()){
            log.info("fetching failed❌❌❌");
        }
        log.info("Response::",theaterList.getBody());
        log.info("===Fetching done==== theater Id's :{}", theaterList.getBody().toString());
        return theaterList.getBody();
    }
}
