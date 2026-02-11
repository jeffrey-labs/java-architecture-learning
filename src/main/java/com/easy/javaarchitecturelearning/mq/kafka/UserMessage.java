package com.easy.javaarchitecturelearning.mq.kafka;


import lombok.Data;

import java.io.Serializable;

/**
 * 自定义消息实体
 */
@Data
public class UserMessage implements Serializable {
    private String userId;
    private String username;
    private String content;
    private Long sendTime;
}