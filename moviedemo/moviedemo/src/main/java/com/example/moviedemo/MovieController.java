package com.example.moviedemo;

import jakarta.persistence.PostLoad;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin("http://localhost:3000")
public class MovieController {
    @Autowired
    public MovieReposiitory repo;
    @PostMapping("/post")
    public Movie addReview(@RequestBody Movie m){
        return repo.save(m);
    }
    @GetMapping
    public List<Movie> view(){
        return repo.findAll();
    }
}
