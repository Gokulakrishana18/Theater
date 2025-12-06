package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TheaterShowTimeResponse {
    private TheaterEntity theater;
    private List<ShowTimeResponse> shows;

}
