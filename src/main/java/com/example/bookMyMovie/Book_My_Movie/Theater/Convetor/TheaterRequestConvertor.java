package com.example.bookMyMovie.Book_My_Movie.Theater.Convetor;

import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import org.springframework.stereotype.Component;

@Component
public class TheaterRequestConvertor {

    public TheaterEntity convertorTheaterDtoToTheater(TheaterDto theaterDto){
        TheaterEntity theaterEntity = new TheaterEntity();
        theaterEntity.setTheaterName(theaterDto.getTheaterName());
        theaterEntity.setLocation(theaterDto.getLocation());
        theaterEntity.setAddress(theaterDto.getAddress());
        theaterEntity.setActive(theaterDto.isActive());
        theaterEntity.setScreenCount(theaterDto.getScreenDto().size());
        return theaterEntity;
    }

}
