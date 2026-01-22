package com.hb.hotelbooking.service;

import com.hb.hotelbooking.model.User;
import com.hb.hotelbooking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User updateUser(Long id, User userData) {
        User user = repo.findById(id).orElseThrow();
        user.setUsername(userData.getUsername());
        user.setEmail(userData.getEmail());
        return repo.save(user);
    }

    public void deleteUser(Long id) {
        repo.deleteById(id);
    }

    public User getUser(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<User> getUsers() {
        return repo.findAll();
    }
}
