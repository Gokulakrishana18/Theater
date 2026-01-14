package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.Data;

import java.util.List;

@Data
public class ScreenResponse {

    List<ShowTimeResponse> showTimeResponseList;
}
