package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.Optional;

public interface UserService {

    Optional<User> getUserById(Long userId);
}
