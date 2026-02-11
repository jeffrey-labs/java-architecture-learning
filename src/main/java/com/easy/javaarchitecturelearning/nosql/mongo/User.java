package com.easy.javaarchitecturelearning.nosql.mongo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;
import java.util.List;

/**
 * 用户实体类，映射 MongoDB 的 user 集合（集合名默认类名小写，可通过@Document指定）
 */
@Data // Lombok 自动生成get/set/toString
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "user") // 指定映射的集合名（相当于MySQL的表名）
public class User {
    @Id // 映射 MongoDB 的 _id 字段（主键），MongoDB 会自动生成ObjectId
    private String id;

    @Field("user_name") // 映射集合中的字段名（可选，默认与属性名一致）
    private String userName;

    private Integer age;

    private String gender;

    private List<String> hobbies; // 数组类型，映射 MongoDB 的数组字段

    private Date createTime; // 时间类型，映射 MongoDB 的 Date 字段
}