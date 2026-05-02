package com.example.demo.controller;

import com.example.demo.model.dto.UserRegistrationDto;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

public interface IMvcAuthController {
    String showRegistrationForm(Model model);
    String register(@ModelAttribute UserRegistrationDto dto);
    String showLoginForm();
}
