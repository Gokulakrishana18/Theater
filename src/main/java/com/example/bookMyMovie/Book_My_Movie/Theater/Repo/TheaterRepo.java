package com.example.bookMyMovie.Book_My_Movie.Theater.Repo;

import com.example.bookMyMovie.Book_My_Movie.Theater.Model.TheaterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheaterRepo extends JpaRepository<TheaterEntity,Long> {

    List<TheaterEntity> findByTheaterName(String name);

    List<TheaterEntity> findByLocation(String location);

   TheaterEntity findByTheaterNameAndLocation(String name, String location);
}
