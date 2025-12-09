package com.example.demo.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthUtil {

    public Long getLoggedInUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getPrincipal() == null)
            throw new IllegalStateException("User not authenticated");

        return (Long) auth.getPrincipal();
    }

    public String getLoggedInUserRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getAuthorities() == null)
            throw new IllegalStateException("User not authenticated");

        return auth.getAuthorities()
                .stream()
                .findFirst()
                .orElseThrow()
                .getAuthority();
    }

    public boolean isAdmin() {
        return getLoggedInUserRole().equals("ROLE_ADMIN");
    }
}