package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
//base url 8080
//@CrossOrigin(origins="http://127.0.01:5500")

public class userController {

    private userService userService;

    public userController(userService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@RequestBody user user) {
        userService.save(user);
    }

    @GetMapping("/{id}")
    public Optional<user> find(@PathVariable int id) {
        return userService.find(id);
    }

    @GetMapping
    public List<user> findAll() {
        return userService.findAll();
    }
    //accessing from html page by using fetch(url) then it returns data
}