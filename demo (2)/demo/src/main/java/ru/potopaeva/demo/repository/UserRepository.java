package ru.potopaeva.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.potopaeva.demo.entity.User;

public interface UserRepository extends JpaRepository<User,Integer> {
}
