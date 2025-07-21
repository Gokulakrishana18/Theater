package com.example.bookMyMovie.Book_My_Movie.Theater.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
@Table(name = "Theater")
public class TheaterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @NotNull(message = "Theater name not could be empty")
    private String theaterName;

    @NotNull(message = "Location not could be empty")
    private String location;

    @Min(value = 1, message = "There must be at least one screen")
    private int screenCount;

    private String contactNumber;

    private String address;

    private boolean isActive = true;
}
