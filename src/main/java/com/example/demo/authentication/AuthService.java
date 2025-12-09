package com.example.demo.authentication;

import com.example.demo.authentication.pojo.AuthResponse;
import com.example.demo.authentication.pojo.LoginRequest;
import com.example.demo.authentication.pojo.RegisterRequest;

public interface AuthService {

    void registerUser(RegisterRequest request);

    AuthResponse loginUser(LoginRequest request);

}