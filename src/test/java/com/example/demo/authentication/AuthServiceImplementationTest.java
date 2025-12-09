package com.example.demo.authentication;

import com.example.demo.authentication.pojo.AuthResponse;
import com.example.demo.authentication.pojo.LoginRequest;
import com.example.demo.authentication.pojo.RegisterRequest;
import com.example.demo.security.JwtUtil;
import com.example.demo.user.Role;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceImplementationTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    private final AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
    private final JwtUtil jwtUtil = mock(JwtUtil.class);

    private final AuthServiceImplementation authService =
            new AuthServiceImplementation(userRepository, passwordEncoder, authenticationManager, jwtUtil);

    @Test
    void registerUser_success() {
        RegisterRequest request = new RegisterRequest("john", "john@example.com", "pass");

        when(userRepository.findByUsername("john")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("pass")).thenReturn("encodedPass");

        authService.registerUser(request);
        verify(userRepository, times(1)).save(ArgumentMatchers.any(User.class));
    }

    @Test
    void registerUser_usernameExists_throwsException() {
        RegisterRequest request = new RegisterRequest("john", "john@example.com", "pass");

        when(userRepository.findByUsername("john")).thenReturn(Optional.of(new User()));
        assertThrows(IllegalArgumentException.class, () -> authService.registerUser(request));
    }

    @Test
    void loginUser_success() {
        LoginRequest request = new LoginRequest("john@example.com", "pass");

        User mockUser = User.builder()
                .id(1L)
                .email("john@example.com")
                .password("encoded")
                .role(Role.USER)
                .build();

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);

        when(userRepository.findByEmail("john@example.com"))
                .thenReturn(Optional.of(mockUser));

        when(jwtUtil.generateToken(mockUser)).thenReturn("mockToken");

        AuthResponse response = authService.loginUser(request);
        assertEquals("mockToken", response.getToken());
    }

    @Test
    void loginUser_invalidCredentials_throwsException() {
        LoginRequest request = new LoginRequest("john@example.com", "pass");

        doThrow(new BadCredentialsException("Bad credentials"))
                .when(authenticationManager)
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        assertThrows(IllegalArgumentException.class, () -> authService.loginUser(request));
    }
}
