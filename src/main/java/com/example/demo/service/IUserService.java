package com.example.demo.service;

import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.model.entity.User;

public interface IUserService {
    User register(UserRegistrationDto dto);
}
