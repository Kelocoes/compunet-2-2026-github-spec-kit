package com.example.demo.service;

import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.LoginRequestDto;

public interface IAuthService {
    AuthResponseDto login(LoginRequestDto dto);
}
