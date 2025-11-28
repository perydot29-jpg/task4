package ru.potopaeva.demo.criteria_API;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.springframework.beans.factory.annotation.Autowired;
import ru.potopaeva.demo.entity.Anime;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class criteria_class implements animeRepositoryCriteria {
    private final EntityManager entityManager;

    @Autowired
    public criteria_class(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Anime> getByNameAndRating(String name, Double rating) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Anime> criteriaQuery = criteriaBuilder.createQuery(Anime.class);
        Root<Anime> animeRoot = criteriaQuery.from(Anime.class);
        Predicate namePredicate = criteriaBuilder.equal(animeRoot.get("name"), name);
        Predicate ratingPredicate = criteriaBuilder.equal(animeRoot.get("rating"), rating);
        criteriaQuery.select(animeRoot).where(criteriaBuilder.and(namePredicate,ratingPredicate));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    @Override
    public List<Anime> findAnimeByGenre(String genre) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Anime> criteriaQuery = criteriaBuilder.createQuery(Anime.class);
        Root<Anime> animeRoot = criteriaQuery.from(Anime.class);
        Predicate genrePredicate = criteriaBuilder.equal(animeRoot.get("genre"), genre);
        criteriaQuery.select(animeRoot).where(genrePredicate);
        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}
