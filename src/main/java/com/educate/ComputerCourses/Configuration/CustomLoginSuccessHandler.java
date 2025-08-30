package com.educate.ComputerCourses.Configuration;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;

@Component
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    private static final String ROLE_ADMIN = "ROLE_ADMIN";
    private static final String ROLE_USER = "ROLE_USER";

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        boolean isAdmin = authorities.stream()
                .anyMatch(auth -> ROLE_ADMIN.equals(auth.getAuthority()));

        boolean isUser = authorities.stream()
                .anyMatch(auth -> ROLE_USER.equals(auth.getAuthority()));

        if (isAdmin) {
            response.sendRedirect("/admin/dashboard"); // handled by DashboardController
        } else if (isUser) {
            response.sendRedirect("/user/home"); // handled by DashboardController
        } else {
            response.sendRedirect("/access-denied"); // fallback view
        }

        // Optional logging
        System.out.println("User '" + authentication.getName() + "' logged in with roles: " + authorities);
    }
}
