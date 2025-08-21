package dev.filipefreitas.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.filipefreitas.course.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
