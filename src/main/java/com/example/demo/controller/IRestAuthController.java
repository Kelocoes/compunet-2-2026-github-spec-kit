package com.example.demo.controller;

import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.LoginRequestDto;
import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.model.entity.User;
import org.springframework.http.ResponseEntity;

public interface IRestAuthController {
    ResponseEntity<User> register(UserRegistrationDto dto);

    ResponseEntity<AuthResponseDto> login(LoginRequestDto dto);
}
