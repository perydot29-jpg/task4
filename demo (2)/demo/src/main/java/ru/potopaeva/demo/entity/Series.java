package ru.potopaeva.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="tbl_series")
public class Series {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ManyToOne
    Anime anime;
    String name;
    Integer season;
    String description;
    Double rating;

    public Series() {
    }

    public Series(Anime anime, String name, Integer season, String description, Double rating) {
        this.anime = anime;
        this.name = name;
        this.season = season;
        this.description = description;
        this.rating = rating;
    }

    public Anime getAnime() {
        return anime;
    }

    public void setAnime(Anime anime) {
        this.anime = anime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Series{" +
                "id=" + id +
                ", anime=" + anime +
                ", name='" + name + '\'' +
                ", season=" + season +
                ", description='" + description + '\'' +
                ", rating=" + rating +
                '}';
    }
}
