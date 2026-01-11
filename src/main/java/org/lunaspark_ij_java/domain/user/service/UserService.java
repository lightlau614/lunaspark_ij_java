package org.lunaspark_ij_java.domain.user.service;

import org.lunaspark_ij_java.domain.user.dto.CreateUserDTO;
import org.lunaspark_ij_java.domain.user.dto.UserDTO;
import org.lunaspark_ij_java.domain.user.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * UserService interface defining user business operations.
 * Provides CRUD operations and user-specific business logic.
 */
public interface UserService {

    /**
     * Retrieve all users with associated purchases and bookings
     */
    List<UserDTO> findAll();

    /** Retrieve single user by ID with associated purchases and bookings */
    Optional<UserDTO> findById(String id);

    /** Create new user from DTO */
    User create(CreateUserDTO userDto);

    /** Update existing user by ID */
    Optional<User> update(String id, User user);

    /** Delete user (supports soft delete) */
    void delete(String id, boolean soft);

    /** Find user by email and password for authentication */
    Optional<User> findByEmailPassword(String email, String password);
}
