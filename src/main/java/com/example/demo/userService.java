package com.example.demo;

import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class userService {

    private userRepository userRepository;

    public userService(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public void save(user user) {
        userRepository.save(user);
    }

    public Optional<user> find(int id) {
        return userRepository.findById(id);
    }

    public List<user> findAll() {
        return userRepository.findAll();
    }
}