package com.example.demo.authentication.factory;

import com.example.demo.authentication.pojo.RegisterRequest;
import com.example.demo.rest.model.RestRegisterRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RegisterRequestFactory {

    public static RegisterRequest buildRegisterRequest(RestRegisterRequest restRegisterRequest) {
        return Optional.ofNullable(restRegisterRequest)
                .map(request -> RegisterRequest.builder()
                        .username(request.getUsername())
                        .password(request.getPassword())
                        .email(request.getEmail())
                        .build())
                .orElse(null);
    }
}