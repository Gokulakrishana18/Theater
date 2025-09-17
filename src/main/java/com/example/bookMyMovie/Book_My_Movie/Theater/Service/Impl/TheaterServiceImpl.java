package com.example.bookMyMovie.Book_My_Movie.Theater.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.Theater.Convetor.TheaterRequestConvertor;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.ScreenDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterScreenCompoDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import com.example.bookMyMovie.Book_My_Movie.Theater.Repo.TheaterRepo;
import com.example.bookMyMovie.Book_My_Movie.Theater.RestTemplate.ScreenRestTemplate;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheaterServiceImpl implements TheaterService {

    private final TheaterRepo theaterRepo;

    private final TheaterRequestConvertor theaterRequestConvertor;

    @Autowired
    private ScreenRestTemplate screenRestTemplate;

    public TheaterServiceImpl(TheaterRepo theaterRepo,TheaterRequestConvertor theaterRequestConvertor){
        this.theaterRepo=theaterRepo;
        this.theaterRequestConvertor = theaterRequestConvertor;
    }
    @Override
    public TheaterEntity createTheTheater(TheaterDto theater) {
      TheaterEntity theaterEntityDetails = theaterRequestConvertor.convertorTheaterDtoToTheater(theater);
        TheaterEntity afterSaveTheaterEntity = theaterRepo.save(theaterEntityDetails);
         Long theaterId = afterSaveTheaterEntity.getId();
             if (theater.getScreenDto() != null && !theater.getScreenDto().isEmpty()) {
                 List<ScreenDto> screenList = theater.getScreenDto();;
                 screenList.forEach(screen-> screen.setTheatreId(theaterId));
             screenRestTemplate.saveTheScreenValue(theater.getScreenDto());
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
        return theaterRepo.findByTheaterNameAndLocation(name,location);
    }

    @Override
    public TheaterScreenCompoDto findScreenForMovies(Long movieID,Long theaterId) {
        TheaterScreenCompoDto theaterScreenCompoDto = new TheaterScreenCompoDto();
        List<ScreenDto> screenList = screenRestTemplate.retrieveScreenForMovie(movieID,theaterId);

        Optional<TheaterEntity> theater = theaterRepo.findById(theaterId);
        theaterScreenCompoDto.setTheaterDto(theater);
        theaterScreenCompoDto.setScreenDtoList(screenList);
        return theaterScreenCompoDto;
    }

    @Override
    public List<TheaterEntity>TheaterList() {
        return theaterRepo.findAll();
    }
}
