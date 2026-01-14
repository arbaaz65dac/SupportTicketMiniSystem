package com.anka.SupportTicketApplication.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        
        filterChain.doFilter(request, response);

       
        System.out.println(
                "[" + LocalDateTime.now() + "] " +
                request.getMethod() + " " +
                request.getRequestURI() +
                " | Status: " + response.getStatus()
        );
    }
}
