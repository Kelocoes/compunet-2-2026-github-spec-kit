package com.example.demo.service.impl;

import com.example.demo.mapper.IUserMapper;
import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.LoginRequestDto;
import com.example.demo.model.entity.User;
import com.example.demo.repository.IUserRepository;
import com.example.demo.security.JwtProvider;
import com.example.demo.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtProvider jwtProvider;
    private final IUserRepository userRepository;
    private final IUserMapper userMapper;

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getIdentifier(),
                        dto.getPassword()
                )
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(dto.getIdentifier());
        String token = jwtProvider.generateToken(userDetails);
        
        User user = userRepository.findByUsernameOrEmail(dto.getIdentifier(), dto.getIdentifier())
                .orElseThrow();

        return userMapper.toAuthResponseDto(
                user,
                token,
                "Bearer",
                jwtProvider.getExpirationTime()
        );
    }
}
