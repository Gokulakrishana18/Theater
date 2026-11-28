package com.example.bookMyMovie.Book_My_Movie.Theater.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.Theater.Convetor.TheaterRequestConvertor;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.*;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import com.example.bookMyMovie.Book_My_Movie.Theater.Repo.TheaterRepo;
import com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate.ScreenRestTemplate;
import com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate.UserServiceRestTemplate;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.TheaterService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TheaterServiceImpl implements TheaterService {

    private final TheaterRepo theaterRepo;

    private final TheaterRequestConvertor theaterRequestConvertor;

    private final UserServiceRestTemplate userServiceRestTemplate;

    @Autowired
    private ScreenRestTemplate screenRestTemplate;

    public TheaterServiceImpl(TheaterRepo theaterRepo, TheaterRequestConvertor theaterRequestConvertor, UserServiceRestTemplate userServiceRestTemplate) {
        this.theaterRepo = theaterRepo;
        this.theaterRequestConvertor = theaterRequestConvertor;
        this.userServiceRestTemplate = userServiceRestTemplate ;
    }

    @Override
    @Transactional
    public TheaterEntity createTheTheater(TheaterDto theater, String token) {
        TheaterEntity theaterEntityDetails = theaterRequestConvertor.convertorTheaterDtoToTheater(theater);
        TheaterEntity afterSaveTheaterEntity = theaterRepo.save(theaterEntityDetails);
        Long theaterId = afterSaveTheaterEntity.getId();
        try{
                OwnerDetailsDto ownerDetailsDto = theater.getOwnerDetails();
                if (ownerDetailsDto != null) {
                    ownerDetailsDto.setTheaterId(theaterId);
                    log.info("===Calling user service for create owner====");
                    userServiceRestTemplate.createOwner(ownerDetailsDto,token);
                }
            if (theater.getScreenDto() != null && !theater.getScreenDto().isEmpty()) {
                List<ScreenDto> screenList = theater.getScreenDto();
                screenList.forEach(screen -> screen.setTheatreId(theaterId));
                screenRestTemplate.saveTheScreenValue(theater.getScreenDto());
            }
        }catch (Exception ex){
            throw new RuntimeException("Error creating theater : " + ex.getMessage());

        }
        return afterSaveTheaterEntity;
    }

    @Override
    public List<TheaterEntity> findByName(String name) {
        return theaterRepo.findByTheaterName(name);
    }

    @Override
    public List<TheaterEntity> findByLocation(String location) {
        return theaterRepo.findByLocation(location);
    }

    @Override
    public TheaterEntity findTheTheaterByLocation(String name, String location) {
        return theaterRepo.findByTheaterNameAndLocation(name, location);
    }

    @Override
    public TheaterScreenCompoDto findScreenForMovies(Long movieID, Long theaterId) {
        TheaterScreenCompoDto theaterScreenCompoDto = new TheaterScreenCompoDto();
        List<ScreenDto> screenList = screenRestTemplate.retrieveScreenForMovie(movieID, theaterId);

        Optional<TheaterEntity> theater = theaterRepo.findById(theaterId);
        theaterScreenCompoDto.setTheaterDto(theater);
        theaterScreenCompoDto.setScreenDtoList(screenList);
        return theaterScreenCompoDto;
    }

    @Override
    public List<TheaterEntity> TheaterList() {
        return theaterRepo.findAll();
    }

    @Override
    public List<TheaterShowTimeResponse> findTheaterByMovie(Long movieId) {
        log .info("Enter into the service class for fetch movie :{}",movieId);
       ScreenResponse screenResponse = screenRestTemplate.retrieveTheaterByMovieId(movieId);
        List<ShowTimeResponse> showTimeList = screenResponse.getShowTimeResponseList();
        log.info("ShowList:{}",showTimeList);
        // Group shows by theaterId
        Map<Long, List<ShowTimeResponse>> showsByTheater = showTimeList.stream()
                .collect(Collectors.groupingBy(ShowTimeResponse::getTheaterId));

        // Fetch all theaters at once
        List<Long> theaterIds = new ArrayList<>(showsByTheater.keySet());
        List<TheaterEntity> theaters = theaterRepo.findAllById(theaterIds);

        // Build final response
        List<TheaterShowTimeResponse> result = new ArrayList<>();
        for (TheaterEntity theater : theaters) {
            TheaterShowTimeResponse response = new TheaterShowTimeResponse();
            response.setTheater(theater);
            response.setShows(showsByTheater.get(theater.getId())); // List instead of single
            result.add(response);
        }

        return result;
    }

    @Override
    public List<TheaterEntity> getTheaterList(Long userId) {
       List<Long> theaterIds = userServiceRestTemplate.fetchTheaterId(userId);
       List<TheaterEntity> theaterEntityList = theaterRepo.findAllById(theaterIds);
        return theaterEntityList;
    }



}
