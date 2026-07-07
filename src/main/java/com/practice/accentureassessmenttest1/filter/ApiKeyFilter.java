package com.practice.accentureassessmenttest1.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("Inside filter");

        String apiKey = request.getHeader("X-API_KEY");

        String uri = request.getRequestURI();

        if(apiKey == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing api key");
            return;
        }

        // Apply security only for actuator endpoints
        if (uri.startsWith("/actuator")) {

            String role = request.getHeader("Role");

            if (role == null || !role.equals("ADMIN")) {

                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("Access Denied");

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
