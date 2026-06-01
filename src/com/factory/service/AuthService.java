package com.factory.service;

import com.factory.model.User;
import com.factory.persistence.UserRepository;
import com.factory.util.HashUtils;

public class AuthService {
    private UserRepository userRepo;

    public AuthService(UserRepository repo) {
        this.userRepo = repo;
    }

    public User login(String username, String password) {
        User user = this.userRepo.findByUsername(username);
        if (user == null) {
            return null;
        } else {
            String hashed = HashUtils.sha256(password);
            return hashed.equals(user.getPasswordHash()) ? user : null;
        }
    }
}
