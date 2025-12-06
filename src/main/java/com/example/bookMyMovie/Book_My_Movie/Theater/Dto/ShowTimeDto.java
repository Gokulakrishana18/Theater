package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowTimeDto {

    private Long id;
    private Long movieId;
    private Long screenId;
    private String showName;
    private String time;
    private boolean isActive;
}
