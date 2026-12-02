package com.AirBnb.airbnbApp.Security;

import com.AirBnb.airbnbApp.dto.LoginDtoRequest;
import com.AirBnb.airbnbApp.dto.SignUpDto;
import com.AirBnb.airbnbApp.dto.UserDto;
import com.AirBnb.airbnbApp.entity.Role;
import com.AirBnb.airbnbApp.entity.User;
import com.AirBnb.airbnbApp.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserDto signUp(SignUpDto signUpDto){
        Optional<User> user = userRepository.findByEmail(signUpDto.getEmail());
        if(!user.isEmpty()){
            throw new RuntimeException("User already exist with email" + signUpDto.getEmail());
        }
        User newUser = modelMapper.map(signUpDto , User.class);
        newUser.setRoles(Set.of(Role.Guest));
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        userRepository.save(newUser);

        return modelMapper.map(newUser , UserDto.class);

    }

    public String[] login(LoginDtoRequest loginDtoRequest){
         Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDtoRequest.getEmail(),loginDtoRequest.getPassword())
        );
         User user = (User) authentication.getPrincipal();
         String accessToken = jwtService.generateAccessToken(user);

        String[] tokens = new String[2];
        tokens[0] = accessToken;

        String refreshToken = jwtService.generateRefreshToken(user);
        tokens[1] = refreshToken;

        return tokens;



    }


}
