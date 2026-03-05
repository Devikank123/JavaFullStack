package com.example.moviedemo;


import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieReposiitory extends JpaRepository<Movie,Long> {
}
