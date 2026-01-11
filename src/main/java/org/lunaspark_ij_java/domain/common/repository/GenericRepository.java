package org.lunaspark_ij_java.domain.common.repository;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.FindAndModifyOptions;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Generic MongoDB Repository providing basic CRUD operations and soft delete functionality.
 * Uses Spring Data MongoDB and Lombok for dependency injection.
 *
 * @param <T> Entity type
 */
public abstract class GenericRepository<T> {

    protected final MongoTemplate mongoTemplate;
    private final Class<T> entityClass;

    // Manual constructor - matches super() call exactly
    protected GenericRepository(Class<T> entityClass, MongoTemplate mongoTemplate) {
        this.entityClass = entityClass;
        this.mongoTemplate = mongoTemplate;
    }

    /**
     * Find a single document matching the query.
     *
     * @param query MongoDB query criteria
     * @return Optional containing the found entity or empty if not found
     */
    public Optional<T> findOne(Query query) {
        return Optional.ofNullable(mongoTemplate.findOne(query, entityClass));
    }

    /**
     * Find multiple documents matching the query.
     *
     * @param query MongoDB query criteria
     * @return List of matching entities
     */
    public List<T> find(Query query) {
        return mongoTemplate.find(query, entityClass);
    }

    /**
     * Find document by its ID.
     *
     * @param id Document ID
     * @return Optional containing the entity or empty if not found
     */
    public Optional<T> findById(String id) {
        return Optional.ofNullable(mongoTemplate.findById(id, entityClass));
    }

    /**
     * Create/insert a new document.
     *
     * @param entity Entity to insert
     * @return Inserted entity
     */
    public T create(T entity) {
        return mongoTemplate.insert(entity);
    }

    /**
     * Update document matching the query and return the updated document.
     *
     * @param query Query to find the document
     * @param update Update operations to apply
     * @return Optional containing updated entity or empty if not found
     */
    public Optional<T> update(Query query, Update update) {
        FindAndModifyOptions options = FindAndModifyOptions.options().returnNew(true);
        return Optional.ofNullable(
                mongoTemplate.findAndModify(query, update, options, entityClass));
    }

    /**
     * Update document by ID and return the updated document.
     *
     * @param id Document ID
     * @param update Update operations to apply
     * @return Optional containing updated entity or empty if not found
     */
    public Optional<T> updateById(String id, Update update) {
        Query query = new Query(Criteria.where("_id").is(id));
        return update(query, update);
    }

    /**
     * Delete document matching the query (supports soft delete).
     * Soft delete sets isDeleted=true and deletedOn timestamp.
     * Hard delete permanently removes the document.
     *
     * @param query Query to find the document
     * @param soft true for soft delete, false for hard delete
     */
    public void delete(Query query, boolean soft) {
        if (soft) {
            Update update = new Update()
                    .set("deletedOn", new Date())
                    .set("isDeleted", true);
            mongoTemplate.updateFirst(query, update, entityClass);
        } else {
            mongoTemplate.remove(query, entityClass);
        }
    }

    /**
     * Delete document by ID (supports soft delete).
     *
     * @param id Document ID
     * @param soft true for soft delete, false for hard delete
     */
    public void deleteById(String id, boolean soft) {
        Query query = new Query(Criteria.where("_id").is(id));
        delete(query, soft);
    }
}
