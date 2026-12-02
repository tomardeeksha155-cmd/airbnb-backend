package com.AirBnb.airbnbApp.controller;

import com.AirBnb.airbnbApp.Security.AuthService;
import com.AirBnb.airbnbApp.dto.LoginDtoRequest;
import com.AirBnb.airbnbApp.dto.LoginResponseDto;
import com.AirBnb.airbnbApp.dto.SignUpDto;
import com.AirBnb.airbnbApp.dto.UserDto;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    ResponseEntity<UserDto> signUp (@RequestBody SignUpDto signUpDto){
        UserDto user = authService.signUp(signUpDto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    ResponseEntity<LoginResponseDto> login (@RequestBody LoginDtoRequest loginDtoRequest, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){
        String [] tokens = authService.login(loginDtoRequest);
        Cookie cookie = new Cookie("refreshToken", tokens[1]);
        cookie.setHttpOnly(true);

        httpServletResponse.addCookie(cookie);

        return new ResponseEntity<>(new LoginResponseDto(tokens[0]), HttpStatus.OK);

    }
}
