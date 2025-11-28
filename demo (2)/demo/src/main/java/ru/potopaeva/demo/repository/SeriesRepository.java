package ru.potopaeva.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.potopaeva.demo.entity.Anime;
import ru.potopaeva.demo.entity.Series;

import java.util.List;

public interface SeriesRepository extends JpaRepository<Series,Integer> {
    List<Series> findByAnime(Anime anime);
}
