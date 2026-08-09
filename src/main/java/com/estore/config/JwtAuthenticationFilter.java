package com.estore.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtProvider jwtProvider,
            CustomUserDetailsService userDetailsService) {

        this.jwtProvider = jwtProvider;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader(JwtConstant.JWT_HEADER);

        System.out.println("====================================");
        System.out.println("URI : " + request.getRequestURI());
        System.out.println("Authorization Header : " + header);

        if (header != null && header.startsWith(JwtConstant.JWT_PREFIX)) {

            String token = header.substring(7);

            System.out.println("JWT Token Found");

            if (jwtProvider.validateToken(token)
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

            	String email = jwtProvider.getUsernameFromToken(token);

            	System.out.println("==================================");
            	System.out.println("Email From Token : " + email);

            	UserDetails userDetails =
            	        userDetailsService.loadUserByUsername(email);

            	System.out.println("Loaded User : " + userDetails.getUsername());
            	System.out.println("Authorities : " + userDetails.getAuthorities());

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);

                System.out.println("Authentication Stored Successfully");
                System.out.println("====================================");
            }
        }

        filterChain.doFilter(request, response);
    }
}