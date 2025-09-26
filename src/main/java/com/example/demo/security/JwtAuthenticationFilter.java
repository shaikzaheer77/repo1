//package com.example.demo.security;
//
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.web.filter.OncePerRequestFilter;
//import com.example.demo.service.HelperDetailsService;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import org.springframework.stereotype.Component;
//
//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    private final JwtUtil jwtUtil;
//    private final HelperDetailsService helperDetailsService;
//
//    public JwtAuthenticationFilter(JwtUtil jwtUtil, HelperDetailsService helperDetailsService) {
//        this.jwtUtil = jwtUtil;
//        this.helperDetailsService = helperDetailsService;
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//
//        String authHeader = request.getHeader("Authorization");
//        String username = null;
//        String token = null;
//
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            token = authHeader.substring(7);
//            try { username = jwtUtil.extractUsername(token); } 
//            catch (Exception e) { System.out.println("Invalid JWT: " + e.getMessage()); }
//        }
//
//        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//            UserDetails userDetails = helperDetailsService.loadUserByUsername(username);
//            if (jwtUtil.validateToken(token, userDetails)) {
//                UsernamePasswordAuthenticationToken authToken =
//                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//            }
//        }
//        filterChain.doFilter(request, response);
//    }
//}

package com.example.demo.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.HelperDetailsService;
import com.example.demo.service.UserDetailsServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final HelperDetailsService helperDetailsService;
    private final UserDetailsServiceImpl userDetailsService;

    public JwtAuthenticationFilter(JwtUtil jwtUtil,
                                   HelperDetailsService helperDetailsService,
                                   UserDetailsServiceImpl userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.helperDetailsService = helperDetailsService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String username = null;
        String token = null;

        // Debug incoming request
        System.out.println("🔍 Incoming request: " + request.getMethod() + " " + request.getRequestURI());
        System.out.println("🔍 Authorization header: " + authHeader);

        // Extract token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            System.out.println("🔑 Extracted JWT: " + token);

            try {
                username = jwtUtil.extractUsername(token);
                System.out.println("👤 Extracted username from token: " + username);
            } catch (Exception e) {
                System.out.println("❌ Invalid JWT: " + e.getMessage());
            }
        }

        // Authenticate user
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = null;
            boolean isHelper = false;

            // Try loading as helper first
            try {
                userDetails = helperDetailsService.loadUserByUsername(username);
                isHelper = true;
                System.out.println("✅ Loaded Helper: " + userDetails.getUsername());
            } catch (Exception e) {
                System.out.println("⚠️ Not a helper, trying UserDetailsServiceImpl...");
            }

            if (userDetails == null) {
                try {
                    userDetails = userDetailsService.loadUserByUsername(username);
                    System.out.println("✅ Loaded User: " + userDetails.getUsername());
                } catch (Exception e) {
                    System.out.println("❌ Failed to load user: " + e.getMessage());
                }
            }

            if (userDetails != null && jwtUtil.validateToken(token, userDetails)) {
                System.out.println("✅ Token validated successfully for: " + userDetails.getUsername());

                if (isHelper) {
                    userDetails = org.springframework.security.core.userdetails.User.builder()
                            .username(userDetails.getUsername())
                            .password(userDetails.getPassword())
                            .authorities("ROLE_HELPER")
                            .build();
                    System.out.println("🔑 Assigned role: ROLE_HELPER");
                } else {
                    userDetails = org.springframework.security.core.userdetails.User.builder()
                            .username(userDetails.getUsername())
                            .password(userDetails.getPassword())
                            .authorities("ROLE_USER")
                            .build();
                    System.out.println("🔑 Assigned role: ROLE_USER");
                }

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);

                System.out.println("✅ SecurityContext updated for user: " + username);
            } else {
                System.out.println("❌ Token validation failed for: " + username);
            }
        }

        filterChain.doFilter(request, response);
    }
}
