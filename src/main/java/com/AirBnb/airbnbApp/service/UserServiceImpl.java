package com.AirBnb.airbnbApp.service;

import com.AirBnb.airbnbApp.entity.User;
import com.AirBnb.airbnbApp.exception.ResourceNotFoundException;
import com.AirBnb.airbnbApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        return userRepository.findByEmail(username).orElseThrow(
                () -> new ResourceNotFoundException("User not found with email"+ username)
        );
    }

    public User getUserById(Long userId){
        User user = userRepository.findById(userId).orElseThrow(
                () ->new ResourceNotFoundException("User not found with id"+ userId)
        );

        return user;
    }

}
