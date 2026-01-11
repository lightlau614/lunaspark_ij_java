package org.lunaspark_ij_java.domain.user.repository;

import  org.lunaspark_ij_java.domain.common.repository.GenericRepository;
import  org.lunaspark_ij_java.domain.user.entity.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.core.MongoTemplate;

/**
 * UserRepository
 *
 * Repository class responsible for User data operations.
 * Extends GenericRepository<User> to inherit CRUD and MongoDB operations.
 * Uses MongoTemplate for database communication.
 *
 * Additional User-specific query methods can be added here,
 * such as finding by username or email.
 */
@Repository
public class UserRepository extends GenericRepository<User> {

    /**
     * Constructor
     *
     * @param mongoTemplate Spring-provided MongoTemplate for MongoDB operations
     */
    public UserRepository(MongoTemplate mongoTemplate) {
        super(User.class, mongoTemplate);
    }

    /**
     * Example: Custom query methods can be added here
     *
     * You can extend functionality with methods like:
     * public Optional<User> findByUsername(String username) {
     *     // Implementation using mongoTemplate
     * }
     *
     * Common custom methods for User repository:
     * - findByUsername(String username)
     * - findByEmail(String email)
     * - findByEmailOrUsername(String emailOrUsername)
     * - existsByUsername(String username)
     */
}
