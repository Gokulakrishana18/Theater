package com.example.bookMyMovie.Book_My_Movie.Theater.Controller;

import com.example.bookMyMovie.Book_My_Movie.Theater.Dto.TheaterDto;
import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import com.example.bookMyMovie.Book_My_Movie.Theater.Service.TheaterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/theater")
public class TheaterController {

    private TheaterService theaterService;

    public TheaterController(TheaterService theaterService){
        this.theaterService= theaterService;
    }

    @PostMapping
    public ResponseEntity<TheaterEntity> creteTheTheater(@Valid @RequestBody TheaterDto theater){
        TheaterEntity theaterEntityResponse = theaterService.createTheTheater(theater);
        return ResponseEntity.status(HttpStatus.OK).body(theaterEntityResponse);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<TheaterEntity>> findByName(@PathVariable String name){
       List<TheaterEntity> theaterEntity = theaterService.findByName(name);
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(theaterEntity);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<TheaterEntity>> findByLocation(@PathVariable String location){
       List<TheaterEntity> theaterEntity = theaterService.findByLocation(location);
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(theaterEntity);
    }
    @GetMapping("/name/{name}/location/{location}")
    public ResponseEntity<TheaterEntity> findByNameAndLocation(@PathVariable String name,
                                                               @PathVariable  String location){
      TheaterEntity theaterEntity = theaterService.findTheTheaterByLocation(name,location);
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(theaterEntity);
    }
}
