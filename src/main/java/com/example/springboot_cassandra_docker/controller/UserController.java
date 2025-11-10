package com.example.springboot_cassandra_docker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_cassandra_docker.model.User;
import com.example.springboot_cassandra_docker.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserRepo repo;

    @PostMapping("/users")
    public List<User> saveUsers(@RequestBody List<User> users) {
        return repo.insert(users);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return repo.findAll();
    }

    @GetMapping("/users/age/{age}")
    public List<User> getByAge(@PathVariable int age) {
        return repo.findByAgeGreaterThan(age);
    }
}
