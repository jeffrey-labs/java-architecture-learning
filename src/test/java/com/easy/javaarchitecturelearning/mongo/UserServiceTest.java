package com.easy.javaarchitecturelearning.mongo;


import com.easy.javaarchitecturelearning.nosql.mongo.User;
import com.easy.javaarchitecturelearning.nosql.mongo.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    // Test saving a user
    @Test
    public void testSaveUser() {
        User user = new User();
        user.setUserName("李四8888888");
        user.setAge(28);
        user.setGender("男");
        user.setHobbies(Arrays.asList("阅读", "跑步"));
        user.setCreateTime(new Date());
        User saveUser = userService.saveUser(user);
        System.out.println("新增用户：" + saveUser);
    }

    // Test conditional query
    @Test
    public void testFindUserByCondition() {
        List<User> userList = userService.findUserByCondition();
        System.out.println("条件查询结果：" + userList);
    }

    // Test paginated query
    @Test
    public void testFindUserByPage() {
        Page<User> userPage = userService.findUserByPage();
        System.out.println("总条数：" + userPage.getTotalElements());
        System.out.println("分页数据：" + userPage.getContent());
    }
}