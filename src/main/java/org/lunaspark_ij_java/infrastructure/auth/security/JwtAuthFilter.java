package org.lunaspark_ij_java.infrastructure.auth.security;

import jakarta.servlet.FilterChain;
// Servlet filter chain, used to pass request/response through multiple filters

import jakarta.servlet.ServletException;
// Servlet exception handling, used to throw errors inside filters

import jakarta.servlet.http.HttpServletRequest;
// HTTP request object, allows access to headers, parameters, etc.

import jakarta.servlet.http.HttpServletResponse;
// HTTP response object, allows setting status code and response content

import org.lunaspark_ij_java.infrastructure.auth.service.JwtService;
import org.lunaspark_ij_java.infrastructure.auth.service.UserDetailsServiceImpl;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// Spring Security Authentication implementation,
// encapsulates user details and granted authorities

import org.springframework.security.core.context.SecurityContextHolder;
// Global Spring Security context holder,
// stores authentication information for the current request

import org.springframework.security.core.userdetails.UserDetails;
// Spring Security standard user interface representing authenticated user data

import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
// Used to build request-related authentication details (IP address, session ID)

import org.springframework.stereotype.Component;
// Marks this class as a Spring Bean for component scanning

import org.springframework.web.filter.OncePerRequestFilter;
// Spring Security base filter that guarantees execution once per request

import java.io.IOException;
// I/O exception commonly used in filter chains

/**
 * ✅ JWT Authentication Filter
 *
 * - Intercepts incoming HTTP requests
 * - Extracts and validates Authorization Bearer JWT
 * - Populates Spring SecurityContext upon successful validation
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService; // Responsible for parsing and validating JWT
    private final UserDetailsServiceImpl userDetailsService; // Loads user details and roles

    // Constructor-based dependency injection
    public JwtAuthFilter(JwtService jwtService,
                         UserDetailsServiceImpl userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Core Spring Security filter method
     * Executed once for every incoming HTTP request
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1️⃣ Extract Authorization header from the request
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;

        // If Authorization header is missing or does not start with "Bearer ",
        // skip authentication and continue the filter chain
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2️⃣ Extract JWT token (remove "Bearer " prefix)
        jwt = authHeader.substring(7);

        // 3️⃣ Extract username / email / role identifier from JWT
        username = jwtService.extractUsername(jwt);

        // 4️⃣ If username exists and SecurityContext has no authentication yet
        if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            // Load user details (assigns ROLE_USER or ROLE_ADMIN internally)
            UserDetails userDetails =
                    this.userDetailsService.loadUserByUsername(username);

            // 5️⃣ Validate JWT (username match + token not expired)
            if (jwtService.isTokenValid(jwt, userDetails)) {

                // Create authenticated token containing user and authorities
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                // Attach request-specific details (IP address, session ID)
                authToken.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                // 6️⃣ Store authentication in SecurityContext
                // Controllers can now access the authenticated user
                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authToken);
            }
        }

        // 7️⃣ Continue with the next filter in the chain
        filterChain.doFilter(request, response);
    }
}
