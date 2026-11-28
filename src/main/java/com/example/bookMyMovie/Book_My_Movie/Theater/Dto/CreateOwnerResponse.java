package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOwnerResponse {
    private Long userId;
    private String name;
    private String email;
    private String role;
    private String position;
}
