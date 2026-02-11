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

    // 新增用户
    public User saveUser(User user) {
        return mongoTemplate.save(user);
    }

    // 条件查询：年龄大于20且性别为男的用户
    public List<User> findUserByCondition() {
        // 构造查询条件
        Query query = new Query();
        query.addCriteria(Criteria.where("age").gt(20) // age > 20
                .and("gender").is("男")); // gender = 男
        return mongoTemplate.find(query, User.class);
    }

    // 分页+排序查询：按年龄降序，第1页，每页2条
    public Page<User> findUserByPage() {
        // 1. 构造分页参数（page从0开始，第1页对应page=0）
        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Direction.DESC, "age"));

        // 2. 构造查询条件（无条件则查所有）
        Query query = new Query().with(pageable);

        // 3. 查询数据列表
        List<User> userList = mongoTemplate.find(query, User.class);

        // 4. 查询总条数（用于分页）
        long total = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), User.class);

        // 5. 封装分页结果
        return PageableExecutionUtils.getPage(userList, pageable, () -> total);
    }

    // 删除用户（按ID）
    public void deleteUserById(String id) {
        Query query = new Query(Criteria.where("id").is(id));
        mongoTemplate.remove(query, User.class);
    }
}