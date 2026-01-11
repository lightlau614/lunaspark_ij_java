package org.lunaspark_ij_java.infrastructure.auth.service;

// JWT standard Claims (payload), stores user information
// such as sub, email, role, etc.
import io.jsonwebtoken.Claims;

// JWT parser/builder utility for parsing and validating JWT tokens
import io.jsonwebtoken.Jwts;

// JWT key generator utility (e.g. HMAC-SHA256)
import io.jsonwebtoken.security.Keys;

// Spring Security interface representing authenticated user details
import org.springframework.security.core.userdetails.UserDetails;

// Marks this class as a Spring-managed Bean
import org.springframework.stereotype.Service;

// Inject values from application.yml / application.properties
import org.springframework.beans.factory.annotation.Value;

import javax.crypto.SecretKey;
// 改：Java Security Key → javax.crypto.SecretKey (JJWT 0.12.x 要求)

import java.util.Date;
// Used for token expiration (exp claim)

import java.util.function.Function;
// Java functional interface, used to map Claims → desired type

import java.util.logging.Logger;
// Java built-in logging utility

/**
 * ✅ JWT Utility Service
 *
 * - Validates and parses Supabase JWT
 * - Extracts username / email from token
 * - Verifies token validity and expiration
 */
@Service
public class JwtService {

    Logger logger = Logger.getLogger(
            "org.lunaspark_ij_java.infrastructure.security"
    );

    // JWT secret injected from application.yml / application.properties
    // ⚠️ Supabase provides `jwt_secret`
    // It must be at least 256 bits for HMAC-SHA256 to work
    @Value("${supabase.jwt_secret}")
    private String SECRET_KEY;

    /**
     * Generate signing key for JWT verification
     */
    private SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    /**
     * Extract username / email / subject from JWT token
     *
     * @param token JWT token (usually from Authorization: Bearer xxx)
     * @return email, sub, or "service_role"
     */
    public String extractUsername(String token) {
        Claims claims = extractAllClaims(token);

        // 1️⃣ Supabase JWT may contain an email field
        String email = claims.get("email", String.class);
        if (email != null) {
            return email;
        }

        // 2️⃣ Standard JWT subject (sub)
        String sub = claims.getSubject();
        if (sub != null) {
            return sub;
        }

        // 3️⃣ Special handling for Supabase service_role
        String role = claims.get("role", String.class);
        if ("service_role".equals(role)) {
            return "service_role";
        }

        logger.warning("⚠️ [JwtService] No usable identifier found in token!");
        return null;
    }

    /**
     * Parse the entire JWT payload (claims)
     * 改：JJWT 0.12.x API 變更
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey())  // 改：setSigningKey() → verifyWith()
                .build()
                .parseSignedClaims(token)  // 改：parseClaimsJws() → parseSignedClaims()
                .getPayload();  // 改：getBody() → getPayload()
    }

    /**
     * Validate whether the JWT token is valid
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()))
                && !isTokenExpired(token);
    }

    /**
     * Check whether the JWT token has expired
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Extract expiration date (exp) from JWT token
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Generic helper method to extract specific claims from JWT
     */
    public <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver
    ) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
}