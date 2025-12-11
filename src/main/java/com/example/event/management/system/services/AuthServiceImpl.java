package com.example.event.management.system.services;

import com.example.event.management.system.model.User;
import com.example.event.management.system.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepo;

    @Override
    public User register(User user) {
        return userRepo.save(user);
    }

    @Override
public User login(String email, String password) {
    User user = userRepo.findByEmail(email);

    if (user != null && user.getPassword().equals(password)) {
        return user;
    }
    return null;
}
}