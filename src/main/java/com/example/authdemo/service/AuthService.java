package com.example.authdemo.service;

import com.example.authdemo.dto.request.LoginRequest;
import com.example.authdemo.dto.request.SignupRequest;
import com.example.authdemo.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
}
