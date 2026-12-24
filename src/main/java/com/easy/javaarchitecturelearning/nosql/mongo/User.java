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
 * User entity mapped to MongoDB's "user" collection (defaults to lowercase class name; customizable via @Document).
 */
@Data // Lombok auto-generates getters, setters, and toString
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "user") // Target MongoDB collection name (equivalent to a MySQL table)
public class User {
    @Id // Maps to MongoDB's _id primary key; MongoDB auto-generates an ObjectId
    private String id;

    @Field("user_name") // Maps to the field name in the collection (optional; defaults to property name)
    private String userName;

    private Integer age;

    private String gender;

    private List<String> hobbies; // Array type, mapped to a MongoDB array field

    private Date createTime; // Date type, mapped to a MongoDB Date field
}