package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import lombok.Data;

import java.util.List;
import java.util.Optional;

@Data
public class TheaterScreenCompoDto {
    private Optional<TheaterEntity> theaterDto;
    private List<ScreenDto> screenDtoList;
}
