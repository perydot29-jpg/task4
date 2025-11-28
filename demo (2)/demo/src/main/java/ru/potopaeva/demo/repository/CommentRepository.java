package ru.potopaeva.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.potopaeva.demo.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment,Integer> {
}
