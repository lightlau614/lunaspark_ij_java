package org.lunaspark_ij_java.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * 🌍 Global exception handler for REST APIs
 *
 * - Centralized place to handle all exceptions thrown by controllers/services
 * - Converts Java exceptions into meaningful HTTP responses
 * - Keeps controllers and services clean (no try-catch everywhere)
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 🔍 Handle resource not found errors (HTTP 404)
     *
     * Triggered automatically when a ResourceNotFoundException is thrown
     * anywhere in the application.
     *
     * Typical use cases:
     * - User not found
     * - Booking not found
     * - Purchase not found
     *
     * @param ex the thrown ResourceNotFoundException
     * @return HTTP 404 response with error details in JSON format
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(
            ResourceNotFoundException ex) {

        // Response body returned to the client
        Map<String, Object> body = new HashMap<>();

        // A machine-readable error code (good for frontend & logging)
        body.put("error", "RESOURCE_NOT_FOUND");

        // Human-readable error message
        body.put("message", ex.getMessage());

        // Timestamp helps with debugging and tracing issues
        body.put("timestamp", Instant.now());

        // Return HTTP 404 (Not Found)
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(body);
    }

    /**
     * ⚠️ Handle validation errors (HTTP 400)
     *
     * Triggered when @Valid or validation annotations fail
     * (e.g. @NotBlank, @Email, @Size).
     *
     * Example:
     * - Missing required field
     * - Invalid email format
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            org.springframework.web.bind.MethodArgumentNotValidException ex) {

        Map<String, Object> body = new HashMap<>();

        body.put("error", "VALIDATION_ERROR");

        // Get the first validation error message
        String message = ex.getBindingResult()
                .getFieldError() != null
                ? ex.getBindingResult().getFieldError().getDefaultMessage()
                : "Invalid input";

        body.put("message", message);
        body.put("timestamp", Instant.now());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(body);
    }

    /**
     * 💥 Fallback handler for all unexpected errors (HTTP 500)
     *
     * This is a safety net:
     * - Catches any exception not explicitly handled above
     * - Prevents stack traces from leaking to the client
     *
     * IMPORTANT:
     * - In production, avoid returning ex.getMessage()
     * - Log the full exception instead
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {

        Map<String, Object> body = new HashMap<>();

        body.put("error", "INTERNAL_SERVER_ERROR");
        body.put("message", ex.getMessage());
        body.put("timestamp", Instant.now());

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(body);
    }
}
