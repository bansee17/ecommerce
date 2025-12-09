package com.example.demo.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AuthUtilTest {

    private AuthUtil authUtil;

    @BeforeEach
    void setUp() {
        authUtil = new AuthUtil();
        SecurityContextHolder.clearContext();
    }

    @Test
    void testGetLoggedInUserId_Success() {
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(5L, null, List.of());

        SecurityContextHolder.getContext().setAuthentication(auth);
        Long userId = authUtil.getLoggedInUserId();
        assertEquals(5L, userId);
    }

    @Test
    void testGetLoggedInUserId_NoAuthentication_ShouldThrow() {
        SecurityContextHolder.clearContext();

        assertThrows(IllegalStateException.class, () -> authUtil.getLoggedInUserId());
    }

    @Test
    void testGetLoggedInUserRole_Success() {
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        10L,
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_USER"))
                );

        SecurityContextHolder.getContext().setAuthentication(auth);
        String role = authUtil.getLoggedInUserRole();
        assertEquals("ROLE_USER", role);
    }

    @Test
    void testGetLoggedInUserRole_NoAuth_ShouldThrow() {
        SecurityContextHolder.clearContext();
        assertThrows(IllegalStateException.class, () -> authUtil.getLoggedInUserRole());
    }

    @Test
    void testIsAdmin_True() {
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        1L,
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
                );

        SecurityContextHolder.getContext().setAuthentication(auth);
        assertTrue(authUtil.isAdmin());
    }

    @Test
    void testIsAdmin_False() {
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        1L,
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_USER"))
                );

        SecurityContextHolder.getContext().setAuthentication(auth);
        assertFalse(authUtil.isAdmin());
    }
}