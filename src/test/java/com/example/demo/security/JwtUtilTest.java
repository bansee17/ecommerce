package com.example.demo.security;

import com.example.demo.user.Role;
import com.example.demo.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    private static final String SECRET =
            "1234567890123456789012345678901234567890";

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil(SECRET, 3600000);
    }

    @Test
    void testGenerateAndValidateToken() {
        User user = User.builder()
                .id(10L)
                .email("test@example.com")
                .role(Role.USER)
                .build();

        String token = jwtUtil.generateToken(user);

        assertNotNull(token);
        assertTrue(jwtUtil.validateToken(token));
    }

    @Test
    void testGetUsername() {
        User user = User.builder()
                .id(22L)
                .email("abc@xyz.com")
                .role(Role.USER)
                .build();

        String token = jwtUtil.generateToken(user);

        assertEquals("abc@xyz.com", jwtUtil.getUsername(token));
    }

    @Test
    void testGetUserId() {
        User user = User.builder()
                .id(55L)
                .email("id@test.com")
                .role(Role.USER)
                .build();

        String token = jwtUtil.generateToken(user);

        assertEquals(55L, jwtUtil.getUserId(token));
    }

    @Test
    void testGetRole() {
        User user = User.builder()
                .id(99L)
                .email("role@test.com")
                .role(Role.ADMIN)
                .build();

        String token = jwtUtil.generateToken(user);

        assertEquals("ADMIN", jwtUtil.getRole(token));
    }

    @Test
    void testValidateToken_InvalidToken() {
        assertFalse(jwtUtil.validateToken("invalid.token.value"));
    }
}