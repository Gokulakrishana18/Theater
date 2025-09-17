package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ScreenDto {
    private Long id;

    private String screenNumber;

    private int seatCount;

    private SeatDto seatDto;

    private boolean isActive;

    private Long theatreId;
}
