package ru.potopaeva.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import ru.potopaeva.demo.entity.Anime;
import ru.potopaeva.demo.entity.Series;
import ru.potopaeva.demo.repository.AnimeRepository;
import ru.potopaeva.demo.repository.SeriesRepository;

import java.util.List;

@Service
public class AnimeServiceImpl implements AnimeService{
    private final AnimeRepository animeRepository;
    private final SeriesRepository seriesRepository;
    private final PlatformTransactionManager transactionManager;

    @Autowired
    public AnimeServiceImpl(AnimeRepository animeRepository, SeriesRepository seriesRepository, PlatformTransactionManager transactionManager) {
        this.animeRepository = animeRepository;
        this.seriesRepository = seriesRepository;
        this.transactionManager=transactionManager;
    }

    @Override
    public void deleeteAnime(String name,Double rating) {
        TransactionStatus status = transactionManager.getTransaction(new
                DefaultTransactionDefinition());
        Anime anime=animeRepository.getByNameAndRating(name,rating);
        try
        {
            List<Series> series = seriesRepository.findByAnime(anime);
            for (Series i : series)
            {
                seriesRepository.delete(i);
            }
            animeRepository.delete(anime);
            transactionManager.commit(status);
        }
        catch (DataAccessException ex)
        {
            transactionManager.rollback(status);
            throw ex;
        }

    }
}
