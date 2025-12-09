package com.example.demo.authentication.factory;

import com.example.demo.authentication.pojo.LoginRequest;
import com.example.demo.rest.model.RestLoginRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LoginRequestFactory {

    public static LoginRequest buildLoginRequest(RestLoginRequest restLoginRequest) {
        return Optional.ofNullable(restLoginRequest)
                .map(loginRequest -> LoginRequest.builder()
                        .email(loginRequest.getEmail())
                        .password(loginRequest.getPassword())
                        .build())
                .orElse(null);
    }
}
