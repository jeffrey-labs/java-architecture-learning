package com.easy.javaarchitecturelearning.nosql.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 继承 MongoRepository<实体类, 主键类型>，自动获得CRUD方法
 */
@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // 自定义查询方法（SpringData 自动解析方法名生成查询）
    // 示例1：按年龄查询用户
    List<User> findByAge(Integer age);

    // 示例2：按年龄范围查询（大于等于min，小于等于max）
    List<User> findByAgeBetween(Integer minAge, Integer maxAge);

    // 示例3：按用户名模糊查询（like）
    List<User> findByUserNameLike(String userName);
}
