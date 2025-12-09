package com.example.demo.authentication;

import com.example.demo.authentication.factory.LoginRequestFactory;
import com.example.demo.authentication.factory.RegisterRequestFactory;
import com.example.demo.rest.api.AuthApi;
import com.example.demo.rest.model.RestLoginRequest;
import com.example.demo.rest.model.RestRegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthenticationController implements AuthApi {

    private final AuthService authService;

    @Override
    public ResponseEntity<String> registerUser(RestRegisterRequest restRegisterRequest) {
        authService.registerUser(RegisterRequestFactory.buildRegisterRequest(restRegisterRequest));
        return ResponseEntity.ok("User registered successfully");
    }

    @Override
    public ResponseEntity<String> loginUser(RestLoginRequest restLoginRequest) {
        String token = authService.loginUser(LoginRequestFactory.buildLoginRequest(restLoginRequest)).getToken();
        return ResponseEntity.ok(token);
    }

}
