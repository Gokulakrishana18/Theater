package com.example.bookMyMovie.Book_My_Movie.Theater.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class TheaterDto {

    @NotNull(message = "Theater is Mandatory field")
    private String theaterName;

    @NotNull(message = "Location is Mandatory field")
    private String location;

    private int screenCount;

    private List<ScreenDto> screenDto;

    private String contactNumber;

    private String address;

    private OwnerDetailsDto ownerDetails;

    private boolean isActive = true;
}
