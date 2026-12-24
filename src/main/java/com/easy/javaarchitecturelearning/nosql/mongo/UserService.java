package com.easy.javaarchitecturelearning.nosql.mongo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private MongoTemplate mongoTemplate;

    // Create or update a user
    public User saveUser(User user) {
        return mongoTemplate.save(user);
    }

    // Conditional query: male users older than 20
    public List<User> findUserByCondition() {
        // Build query criteria
        Query query = new Query();
        query.addCriteria(Criteria.where("age").gt(20) // age > 20
                .and("gender").is("男")); // gender = male
        return mongoTemplate.find(query, User.class);
    }

    // Paginated + sorted query: descending by age, page 1, 2 items per page
    public Page<User> findUserByPage() {
        // 1. Build pagination parameters (page is 0-indexed; page 1 corresponds to page=0)
        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Direction.DESC, "age"));

        // 2. Build query criteria (no criteria queries all records)
        Query query = new Query().with(pageable);

        // 3. Query the data list
        List<User> userList = mongoTemplate.find(query, User.class);

        // 4. Count total matching records (for pagination)
        long total = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), User.class);

        // 5. Wrap paginated result
        return PageableExecutionUtils.getPage(userList, pageable, () -> total);
    }

    // Delete a user by ID
    public void deleteUserById(String id) {
        Query query = new Query(Criteria.where("id").is(id));
        mongoTemplate.remove(query, User.class);
    }
}