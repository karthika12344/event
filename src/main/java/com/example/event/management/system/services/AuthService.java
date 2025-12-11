package com.example.event.management.system.services;

import com.example.event.management.system.model.User;

public interface AuthService {
    User register(User user);
    User login(String email, String password);
}
