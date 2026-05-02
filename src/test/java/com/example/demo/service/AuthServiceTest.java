package com.example.demo.service;

import com.example.demo.mapper.IUserMapper;
import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.LoginRequestDto;
import com.example.demo.model.entity.Role;
import com.example.demo.model.entity.User;
import com.example.demo.repository.IUserRepository;
import com.example.demo.security.JwtProvider;
import com.example.demo.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private UserDetailsService userDetailsService;
    @Mock
    private JwtProvider jwtProvider;
    @Mock
    private IUserRepository userRepository;
    @Mock
    private IUserMapper userMapper;

    @InjectMocks
    private AuthServiceImpl authService;

    private LoginRequestDto loginRequestDto;
    private User user;
    private AuthResponseDto authResponseDto;

    @BeforeEach
    void setUp() {
        loginRequestDto = LoginRequestDto.builder()
                .identifier("testuser")
                .password("password")
                .build();

        user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .role(Role.builder().name("user").build())
                .build();

        authResponseDto = new AuthResponseDto("token", "Bearer", 604800L, "testuser", "user");
    }

    @Test
    void login_Success() {
        when(userDetailsService.loadUserByUsername(anyString())).thenReturn(mock(UserDetails.class));
        when(jwtProvider.generateToken(any())).thenReturn("token");
        when(jwtProvider.getExpirationTime()).thenReturn(604800L);
        when(userRepository.findByUsernameOrEmail(anyString(), anyString())).thenReturn(Optional.of(user));
        when(userMapper.toAuthResponseDto(any(), anyString(), anyString(), anyLong())).thenReturn(authResponseDto);

        AuthResponseDto response = authService.login(loginRequestDto);

        assertNotNull(response);
        assertEquals("token", response.getToken());
        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
    }

    @Test
    void login_AuthenticationFails_ThrowsException() {
        when(authenticationManager.authenticate(any())).thenThrow(new RuntimeException("Bad credentials"));

        assertThrows(RuntimeException.class, () -> {
            authService.login(loginRequestDto);
        });
    }
}
