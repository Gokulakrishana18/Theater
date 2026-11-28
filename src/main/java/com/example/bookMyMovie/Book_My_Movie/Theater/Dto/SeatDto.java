package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.Data;

import java.util.List;

@Data
public class SeatDto {

    private int numberOfRow;
    private int numberColumn;
    private List<SeatTypeDto> seatTypeDtoSet;
    private Long screenId;
}
