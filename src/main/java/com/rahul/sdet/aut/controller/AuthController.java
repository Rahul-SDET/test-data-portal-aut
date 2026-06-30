package com.rahul.sdet.aut.controller;

import com.rahul.sdet.aut.domain.AppUser;
import com.rahul.sdet.aut.dto.AuthDtos;
import com.rahul.sdet.aut.repository.AppUserRepository;
import com.rahul.sdet.aut.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * Issues JWTs for the in-app user store. This is intentionally simple (no OAuth2
 * provider integration) so the automation framework's auth tests stay self-contained,
 * while still exercising real JWT issuance/validation - the part interviewers probe.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(AppUserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDtos.JwtResponse> login(@Valid @RequestBody AuthDtos.LoginRequest request) {
        AppUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        String token = jwtService.generateToken(user.getUsername(), user.getRole());
        return ResponseEntity.ok(new AuthDtos.JwtResponse(token, user.getUsername(), user.getRole()));
    }
}
