package com.laptopstore.service;

import com.laptopstore.entity.User;

public interface UserService {
    User registerUser(User user, String role);
    User findByUsername(String username);
}
