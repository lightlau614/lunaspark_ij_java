package org.lunaspark_ij_java.infrastructure.auth.service;

// Spring Security interface representing basic user information
// (username, password, authorities, etc.)
import org.springframework.security.core.userdetails.UserDetails;

// Spring Security interface used to load user information by username
// (usually implemented by custom services)
import org.springframework.security.core.userdetails.UserDetailsService;

// Exception thrown by Spring Security when a user cannot be found
import org.springframework.security.core.userdetails.UsernameNotFoundException;

// Marks this class as a Spring Bean so it is managed by the Spring container
import org.springframework.stereotype.Service;

// Built-in Spring Security UserDetails implementation
// Used to quickly construct User objects
import org.springframework.security.core.userdetails.User;

import java.util.logging.Logger;
// Java built-in logging utility, used to output logs to console or files

/**
 * ✅ Custom UserDetailsService implementation
 *
 * - Used by Spring Security to load user data during authentication
 * - This example is simplified and assigns roles based on username/email only
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    Logger logger = Logger.getLogger("org.lunaspark_ij_java.infrastructure.security");

    /**
     * This method is called by Spring Security during the authentication process
     *
     * @param usernameOrEmail The username provided by the client
     *                        (can be an email or Supabase sub)
     * @return UserDetails Standard Spring Security user object
     * @throws UsernameNotFoundException Thrown when the user cannot be found
     */
    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail)
            throws UsernameNotFoundException {

        // logger.info("👉 [UserDetailsServiceImpl] Creating UserDetails for: " +
        // usernameOrEmail);

        // Default role is a normal user
        String role = "ROLE_USER";

        // Special handling:
        // If the user is Supabase service_role, grant admin privileges
        if ("service_role".equalsIgnoreCase(usernameOrEmail)) {
            role = "ROLE_ADMIN";
        }

        // Build a Spring Security UserDetails object
        UserDetails user = User
                .withUsername(usernameOrEmail) // username can be email or sub
                .password("{noop}")            // password is not checked (JWT handles validation)
                .authorities(role)             // assign role/authority
                .build();

        // logger.info("✅ [UserDetailsServiceImpl] Created UserDetails with role: " +
        // role);

        return user;
    }
}
