package com.example.bookMyMovie.Book_My_Movie.Theater.Service;

import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterScreenCompoDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterShowTimeResponse;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TheaterService {

    public TheaterEntity createTheTheater(TheaterDto theater,String token);

    public List<TheaterEntity> findByName(String name);

    public List<TheaterEntity> findByLocation(String location);

    public TheaterEntity findTheTheaterByLocation(String name, String location);

    public TheaterScreenCompoDto findScreenForMovies(Long movieID,Long id);

    public List<TheaterEntity> TheaterList();

    public List<TheaterShowTimeResponse> findTheaterByMovie(Long movieId);

    public List<TheaterEntity> getTheaterList(Long userId);
}
