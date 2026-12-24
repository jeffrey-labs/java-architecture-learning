package com.easy.javaarchitecturelearning.mq.kafka;


import lombok.Data;

import java.io.Serializable;

/**
 * Custom message entity
 */
@Data
public class UserMessage implements Serializable {
    private String userId;
    private String username;
    private String content;
    private Long sendTime;
}