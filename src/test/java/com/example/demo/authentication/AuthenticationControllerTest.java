package com.example.demo.authentication;

import com.example.demo.authentication.pojo.AuthResponse;
import com.example.demo.authentication.pojo.LoginRequest;
import com.example.demo.authentication.pojo.RegisterRequest;
import com.example.demo.rest.model.RestLoginRequest;
import com.example.demo.rest.model.RestRegisterRequest;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AuthenticationControllerTest {

    private final AuthService authService = mock(AuthService.class);
    private final AuthenticationController controller = new AuthenticationController(authService);

    @Test
    void registerUser_success() {
        RestRegisterRequest restRequest = new RestRegisterRequest();
        restRequest.setUsername("john");
        restRequest.setPassword("pass");
        restRequest.setEmail("john@example.com");

        doNothing().when(authService).registerUser(any(RegisterRequest.class));

        ResponseEntity<String> response = controller.registerUser(restRequest);

        assertEquals("User registered successfully", response.getBody());
        verify(authService, times(1)).registerUser(any(RegisterRequest.class));
    }

    @Test
    void loginUser_success() {
        RestLoginRequest restRequest = new RestLoginRequest();
        restRequest.setEmail("john@example.com");
        restRequest.setPassword("pass");

        when(authService.loginUser(any(LoginRequest.class)))
                .thenReturn(new AuthResponse("mockToken"));

        ResponseEntity<String> response = controller.loginUser(restRequest);

        assertEquals("mockToken", response.getBody());
        verify(authService, times(1)).loginUser(any(LoginRequest.class));
    }
}
