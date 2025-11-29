package com.restaurantManagement.demo.service;

import org.springframework.stereotype.Service;

import com.restaurantManagement.demo.entity.User;

@Service
public interface UserService {

    User registerUser(User user);
    
    boolean login(String username, String rawPassword);
    
}
