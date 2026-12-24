package com.easy.javaarchitecturelearning.nosql.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Extends MongoRepository<Entity, IdType> to automatically inherit CRUD methods.
 */
@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // Custom query methods (Spring Data automatically derives queries from method names)
    // Example 1: find users by age
    List<User> findByAge(Integer age);

    // Example 2: find users by age range (inclusive of min and max)
    List<User> findByAgeBetween(Integer minAge, Integer maxAge);

    // Example 3: fuzzy search by username (like)
    List<User> findByUserNameLike(String userName);
}
