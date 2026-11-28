package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.Data;

@Data
public class OwnerDetailsDto {

    private String userEmail;
    private String passWord;
    private String name;
    private Long  theaterId;

}
