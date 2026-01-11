package org.lunaspark_ij_java.infrastructure.exception;

/**
 * ✅ Resource Not Found Exception
 *
 * - Thrown when a requested resource does not exist
 * - Commonly used in service or controller layers
 * - Typically mapped to HTTP 404 (Not Found)
 *
 * Example use cases:
 * - User not found
 * - Order not found
 * - Product not found
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor with a custom error message
     *
     * @param message detailed error description
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor with standardized resource + id message
     *
     * Example output:
     * "User with id '123' was not found"
     *
     * @param resourceName name of the resource (e.g. "User", "Order")
     * @param resourceId   identifier of the resource
     */
    public ResourceNotFoundException(String resourceName, Object resourceId) {
        super(String.format(
                "%s with id '%s' was not found",
                resourceName,
                resourceId
        ));
    }
}
