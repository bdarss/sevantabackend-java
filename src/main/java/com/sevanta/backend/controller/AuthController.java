package com.sevanta.backend.controller;

import com.sevanta.backend.model.User;
import com.sevanta.backend.payload.*;
import com.sevanta.backend.repository.UserRepository;
import com.sevanta.backend.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

// HAPUS @CrossOrigin dari sini agar tidak bentrok dengan SecurityConfig
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired AuthenticationManager authenticationManager;
    @Autowired UserRepository userRepository;
    @Autowired PasswordEncoder encoder;
    @Autowired JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Cek email manual
        if (!userRepository.existsByEmail(loginRequest.getEmail())) {
             return ResponseEntity.status(404).body(new ApiResponse<>(true, "Email tidak terdaftar.", null));
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);
            
            User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow();

            LoginResponse data = new LoginResponse();
            data.setAccess_token(jwt);
            data.setExpires_in(86400L);
            data.setUser(user);

            return ResponseEntity.ok(new ApiResponse<>(false, "Login berhasil!", data));

        } catch (Exception e) {
             return ResponseEntity.status(401).body(new ApiResponse<>(true, "Password salah.", null));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(true, "Email sudah terdaftar!", null));
        }

        User user = new User();
        user.setUsername(signUpRequest.getUsername());
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(encoder.encode(signUpRequest.getPassword()));
        user.setFullname(signUpRequest.getFullname());
        user.setPhoto("default.png");

        userRepository.save(user);

        return ResponseEntity.status(201).body(new ApiResponse<>(false, "Registrasi berhasil!", null));
    }
}