package ru.potopaeva.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.potopaeva.demo.entity.Message;

public interface MessageRepository extends JpaRepository<Message,Integer> {
}
