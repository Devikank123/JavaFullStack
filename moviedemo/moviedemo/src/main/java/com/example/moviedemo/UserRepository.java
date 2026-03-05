package com.example.moviedemo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.moviedemo.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}