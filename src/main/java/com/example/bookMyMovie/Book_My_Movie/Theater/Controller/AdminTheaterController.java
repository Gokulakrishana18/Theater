package com.example.bookMyMovie.Book_My_Movie.Theater.Controller;

import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.LearningPayamentService;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.TheaterService;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.UpiPayament;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/theaters")
@RestController
@Slf4j
public class AdminTheaterController {

    private final TheaterService theaterService;

    public AdminTheaterController(TheaterService theaterService) {
        this.theaterService = theaterService;
    }

  @Autowired
  @Qualifier("upiPayament")
  private LearningPayamentService learningPayamentService;

    @PostMapping
    public ResponseEntity<TheaterEntity> creteTheTheater(
            @Valid @RequestBody TheaterDto theater,
        @RequestHeader("Authorization") String Authorization){
        TheaterEntity theaterEntityResponse = theaterService.createTheTheater(theater, Authorization);
        return ResponseEntity.status(HttpStatus.OK).body(theaterEntityResponse);
    }

    @GetMapping("/fetchTheater")
    public ResponseEntity<List<TheaterEntity>> getTheaterList(@RequestParam Long userId){
    List<TheaterEntity> theaterList = theaterService.getTheaterList(userId);
    return ResponseEntity.status(HttpStatus.OK).body(theaterList);
    }

}
