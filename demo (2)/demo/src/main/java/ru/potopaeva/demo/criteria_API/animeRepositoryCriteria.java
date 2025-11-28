package ru.potopaeva.demo.criteria_API;

import org.springframework.data.repository.query.Param;
import ru.potopaeva.demo.entity.Anime;

import java.util.List;

public interface animeRepositoryCriteria {
    List<Anime> getByNameAndRating(String name, Double rating);
    List<Anime>findAnimeByGenre(String genre);
}
