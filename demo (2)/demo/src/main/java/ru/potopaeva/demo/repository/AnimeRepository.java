package ru.potopaeva.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.potopaeva.demo.entity.Anime;
import ru.potopaeva.demo.entity.Series;

import java.util.List;

public interface AnimeRepository extends JpaRepository<Anime,Integer> {
    @Query(value = "SELECT anime FROM Anime anime WHERE genre= :genre")
    List<Anime>findAnimeByGenre(@Param("genre") String genre);
    Anime getByNameAndRating(String name, Double rating);
}
