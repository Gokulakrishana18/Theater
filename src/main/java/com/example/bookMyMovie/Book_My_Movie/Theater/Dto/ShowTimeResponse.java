package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowTimeResponse {
    private ShowTimeDto showTime;
    private Long theaterId;
}
