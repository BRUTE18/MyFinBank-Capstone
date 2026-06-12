package com.myfinbank.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.myfinbank.dto.AuthResponse;
import com.myfinbank.dto.LoginRequest;
import com.myfinbank.dto.LoginResponse;
import com.myfinbank.dto.RegisterRequest;
import com.myfinbank.entity.Role;
import com.myfinbank.entity.User;
import com.myfinbank.repository.UserRepository;
import com.myfinbank.security.JwtUtil;

public class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authService = new AuthServiceImpl(userRepository, passwordEncoder, jwtUtil);
    }

    @Test
    void testRegisterSuccess() {

        RegisterRequest request = new RegisterRequest();
        request.setName("Utkarsh Raj");
        request.setEmail("utkarsh@gmail.com");
        request.setPassword("123456");
        request.setRole("CUSTOMER");

        when(userRepository.existsByEmail("utkarsh@gmail.com")).thenReturn(false);
        when(passwordEncoder.encode("123456")).thenReturn("encryptedPassword");

        AuthResponse response = authService.register(request);

        assertEquals("User registered successfully", response.getMessage());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegisterEmailAlreadyExists() {

        RegisterRequest request = new RegisterRequest();
        request.setName("Utkarsh Raj");
        request.setEmail("utkarsh@gmail.com");
        request.setPassword("123456");
        request.setRole("CUSTOMER");

        when(userRepository.existsByEmail("utkarsh@gmail.com")).thenReturn(true);

        AuthResponse response = authService.register(request);

        assertEquals("Email already registered", response.getMessage());

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testLoginSuccess() {

        LoginRequest request = new LoginRequest();
        request.setEmail("utkarsh@gmail.com");
        request.setPassword("123456");

        User user = new User();
        user.setId(1L);
        user.setName("Utkarsh Raj");
        user.setEmail("utkarsh@gmail.com");
        user.setPassword("encryptedPassword");
        user.setRole(Role.CUSTOMER);

        when(userRepository.findByEmail("utkarsh@gmail.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("123456", "encryptedPassword")).thenReturn(true);
        when(jwtUtil.generateToken(user)).thenReturn("mock-jwt-token");

        LoginResponse response = authService.login(request);

        assertEquals("mock-jwt-token", response.getToken());
        assertEquals("CUSTOMER", response.getRole());
        assertEquals("Utkarsh Raj", response.getName());
        assertEquals("utkarsh@gmail.com", response.getEmail());
    }

    @Test
    void testLoginInvalidPassword() {

        LoginRequest request = new LoginRequest();
        request.setEmail("utkarsh@gmail.com");
        request.setPassword("wrongpassword");

        User user = new User();
        user.setEmail("utkarsh@gmail.com");
        user.setPassword("encryptedPassword");
        user.setRole(Role.CUSTOMER);

        when(userRepository.findByEmail("utkarsh@gmail.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongpassword", "encryptedPassword")).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.login(request);
        });

        assertEquals("Invalid email or password", exception.getMessage());
    }
}