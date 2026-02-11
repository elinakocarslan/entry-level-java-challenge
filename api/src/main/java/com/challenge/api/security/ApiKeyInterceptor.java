package com.challenge.api.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {

    private static final String HEADER_NAME = "X-API-KEY";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String expectedKey = System.getenv("EMPLOYEE_API_KEY");
        //fallback for local/reviewer use
        if (expectedKey == null || expectedKey.isBlank()) {
            expectedKey = "dev-key";
        }
        if (expectedKey == null || expectedKey.trim().isEmpty()) {
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.getWriter().write("Server missing EMPLOYEE_API_KEY");
            return false;
        }

        String providedKey = request.getHeader(HEADER_NAME);
        if (providedKey == null || !expectedKey.equals(providedKey)) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.getWriter().write("Unauthorized");
            return false;
        }

        return true;
    }
}
