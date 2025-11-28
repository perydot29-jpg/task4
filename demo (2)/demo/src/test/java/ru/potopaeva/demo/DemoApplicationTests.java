package ru.potopaeva.demo;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.potopaeva.demo.criteria_API.criteria_class;
import ru.potopaeva.demo.entity.*;
import ru.potopaeva.demo.repository.*;
import ru.potopaeva.demo.service.AnimeService;
import ru.potopaeva.demo.service.AnimeServiceImpl;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class DemoApplicationTests {
	@Autowired
	AnimeRepository animeRepository;
	@Autowired
	UserRepository userRepository;
	@Autowired
	SeriesRepository seriesRepository;
	@Autowired
	MessageRepository messageRepository;
	@Autowired
	CommentRepository commentRepository;
	@Autowired
	AnimeServiceImpl animeService;

	@Test
	void contextLoads() {
	}
	@Test
	void addEntity(){
		Anime anime1=new Anime("AOT","cool","fantasy",9.5);
		Anime anime2=new Anime("MHA","cool","fantasy",8.7);
		Anime anime3=new Anime("Naruto","cool","fantasy",8.9);
		Anime anime4=new Anime("DHS","cool","drama",7.6);
		User user1=new User("Pery","i like cats","pery@gmail.com");
		User user2=new User("Dot","i like dogs","dot@gmail.com");
		Series series=new Series(anime2,"End",4,"blue",9.0);
		Comment comment=new Comment(anime3,user1,9.1,"cool","not have cons");
		Message message=new Message(user1,user2,"AOT","Who u like","done");

		List<Anime> animeList=new ArrayList<>();
		animeList.add(anime1);
		animeList.add(anime2);
		animeList.add(anime3);
		animeList.add(anime4);
		animeRepository.saveAll(animeList);
		userRepository.save(user1);
		userRepository.save(user2);
		seriesRepository.save(series);
		commentRepository.save(comment);
		messageRepository.save(message);
	}

	@Test
	@Transactional
	void getAnime(){
		List<Anime> anime1=animeRepository.findAnimeByGenre("fantasy");
		System.out.println(anime1.get(0).toString());

		Anime anime2=animeRepository.getByNameAndRating("DHS",7.6);
		System.out.println(anime2.toString());
	}
	@Test
	@Transactional
	void deleteAnime(){
		animeService.deleeteAnime("DHS",7.6);
	}

}
