package com.example.demo.controller.impl;

import com.example.demo.controller.IRestAuthController;
import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.LoginRequestDto;
import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.model.entity.User;
import com.example.demo.service.IAuthService;
import com.example.demo.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RestAuthControllerImpl implements IRestAuthController {

    private final IUserService userService;
    private final IAuthService authService;

    @Override
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserRegistrationDto dto) {
        return new ResponseEntity<>(userService.register(dto), HttpStatus.CREATED);
    }

    @Override
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequestDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
