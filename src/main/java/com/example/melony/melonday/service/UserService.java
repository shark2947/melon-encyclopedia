package com.example.melony.melonday.service;

import com.example.melony.melonday.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    User login(String username, String password);
    User register(String username, String password, String nickname);
    User getByUsername(String username);
    boolean existsByUsername(String username);
}
