package ru.potopaeva.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="tbl_comment")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ManyToOne
    Anime anime;
    @ManyToOne
    User user;
    Double rating;
    String pros;
    String cons;

    public Comment() {
    }

    public Comment(Anime anime, User user, Double rating, String pros, String cons) {
        this.anime = anime;
        this.user = user;
        this.rating = rating;
        this.pros = pros;
        this.cons = cons;
    }

    public Anime getAnime() {
        return anime;
    }

    public void setAnime(Anime anime) {
        this.anime = anime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getPros() {
        return pros;
    }

    public void setPros(String pros) {
        this.pros = pros;
    }

    public String getCons() {
        return cons;
    }

    public void setCons(String cons) {
        this.cons = cons;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "id=" + id +
                ", anime=" + anime +
                ", user=" + user +
                ", rating=" + rating +
                ", pros='" + pros + '\'' +
                ", cons='" + cons + '\'' +
                '}';
    }
}
