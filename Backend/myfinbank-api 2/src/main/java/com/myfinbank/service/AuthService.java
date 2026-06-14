package com.myfinbank.service;

import com.myfinbank.dto.AuthResponse;
import com.myfinbank.dto.LoginRequest;
import com.myfinbank.dto.LoginResponse;
import com.myfinbank.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    boolean emailExists(String email);
}