package com.company.authservice.service.impl;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.authservice.entity.User;
import com.company.authservice.payload.LoginRequest;
import com.company.authservice.repository.UserRepository;
import com.company.authservice.service.AuthenticationService;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import java.security.Key;

@Service
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final String JWT_SECRET = "DonKoPakadanaMushkilHiNhiNamumkinHaiDonDonDon";
    private static final Key JWT_SIGNING_KEY = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));

    @Override
    public String login(LoginRequest loginRequest) {

        log.info("Attempting login for user: {}", loginRequest.getEmail());

        User user = userRepository.findByEmail(loginRequest.getEmail());

        boolean isPasswordValid = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
        log.info("Password validation result loginRequest.getPassword() {}: , user.getPassword() {}",
                loginRequest.getPassword(), user.getPassword());
        if (user == null || !isPasswordValid) {
            log.warn("Login failed for user: {}", loginRequest.getEmail());
            throw new IllegalArgumentException("Invalid credentials");
        }
        log.info("Login successful for user: {}", loginRequest.getEmail());

        String token = Jwts.builder()
                .setSubject(user.getEmail())
                .claim("keyy", user.getAddress())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(JWT_SIGNING_KEY, SignatureAlgorithm.HS256)
                .compact();

        log.info("JWT token generated for user: {}", loginRequest.getEmail());

        return token;
    }
}
