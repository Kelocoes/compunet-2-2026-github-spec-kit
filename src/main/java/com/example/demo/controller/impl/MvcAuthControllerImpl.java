package com.example.demo.controller.impl;

import com.example.demo.controller.IMvcAuthController;
import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/mvc/auth")
@RequiredArgsConstructor
public class MvcAuthControllerImpl implements IMvcAuthController {

    private final IUserService userService;

    @Override
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "auth/register";
    }

    @Override
    @PostMapping("/register")
    public String register(@ModelAttribute UserRegistrationDto dto) {
        userService.register(dto);
        return "redirect:/mvc/auth/login?success";
    }

    @Override
    @GetMapping("/login")
    public String showLoginForm() {
        return "auth/login";
    }
}
