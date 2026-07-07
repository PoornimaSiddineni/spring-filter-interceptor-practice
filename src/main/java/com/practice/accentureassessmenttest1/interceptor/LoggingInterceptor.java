package com.practice.accentureassessmenttest1.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        System.out.println("Interceptor");
        System.out.println(request.getMethod());
        System.out.println(request.getRequestURI());
        String role = request.getHeader("Role");

        if(role == null){

            response.setStatus(403);

            return false;
        }

        return true;
    }
}
