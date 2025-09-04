package com.example.graphqlrest.service;

import com.example.graphqlrest.model.User;
import com.example.graphqlrest.repository.DataRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final DataRepository repo;
    public UserService(DataRepository repo) { this.repo = repo; }

    public Optional<User> findById(Long id) { return repo.findUserById(id); }
    public List<User> findAll() { return repo.findAllUsers(); }
    public User create(User u) { return repo.saveUser(u); }
}
