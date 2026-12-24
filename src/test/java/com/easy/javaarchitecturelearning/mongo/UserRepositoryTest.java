package com.easy.javaarchitecturelearning.mongo;



import com.easy.javaarchitecturelearning.nosql.mongo.User;
import com.easy.javaarchitecturelearning.nosql.mongo.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    // Create user
    @Test
    public void testSave() {
        User user = new User();
        user.setUserName("张三");
        user.setAge(25);
        user.setGender("男");
        user.setHobbies(Arrays.asList("篮球", "游戏"));
        user.setCreateTime(new Date());
        // Save (insert or update: updates if id exists, inserts otherwise)
        User saveUser = userRepository.save(user);
        System.out.println("新增用户ID：" + saveUser.getId());
    }

    // Query single user by ID
    @Test
    public void testFindById() {
        Optional<User> userOptional = userRepository.findById("65c8a7b2e8e4b83a7c9d1234"); // Replace with actual ID
        userOptional.ifPresent(user -> System.out.println("查询到用户：" + user));
    }

    // Custom query by age
    @Test
    public void testFindByAge() {
        List<User> userList = userRepository.findByAge(25);
        System.out.println("年龄25的用户：" + userList);
    }

    // Delete user by ID
//    @Test
    public void testDelete() {
        userRepository.deleteById("65c8a7b2e8e4b83a7c9d1234"); // Replace with actual ID
        System.out.println("删除成功");
    }
}