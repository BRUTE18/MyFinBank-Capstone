package com.myfinbank.serviceimpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myfinbank.dto.AuthResponse;
import com.myfinbank.dto.LoginRequest;
import com.myfinbank.dto.LoginResponse;
import com.myfinbank.dto.RegisterRequest;
import com.myfinbank.entity.Role;
import com.myfinbank.entity.User;
import com.myfinbank.repository.UserRepository;
import com.myfinbank.security.JwtUtil;
import com.myfinbank.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        Role selectedRole;

        if (request.getRole() == null || request.getRole().isBlank()) {
            selectedRole = Role.CUSTOMER;
        } else {
            selectedRole = Role.valueOf(request.getRole().toUpperCase());
        }

        if (selectedRole == Role.MANAGER && userRepository.existsByRole(Role.MANAGER)) {
            throw new RuntimeException("Manager account already exists. Only one manager is allowed.");
        }

        if (selectedRole == Role.LOAN_OFFICER && userRepository.existsByRole(Role.LOAN_OFFICER)) {
            throw new RuntimeException("Loan officer account already exists. Only one loan officer is allowed.");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAnnualIncome(request.getAnnualIncome());
        user.setRole(selectedRole);

        userRepository.save(user);

        return new AuthResponse("User registered successfully");
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user);

        return new LoginResponse(
                token,
                user.getRole().name(),
                user.getName(),
                user.getEmail()
        );
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}