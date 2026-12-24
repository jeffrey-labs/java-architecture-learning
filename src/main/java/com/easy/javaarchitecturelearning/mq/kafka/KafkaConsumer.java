package com.easy.javaarchitecturelearning.mq.kafka;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer
 */
@Component
@ConditionalOnProperty(name = "app.mq.kafka.enabled", havingValue = "true")
@Slf4j // Logging annotation
public class KafkaConsumer {

    // Listen to the topic named "test_topic" (matches the topic sent by the producer)
    @KafkaListener(topics = "test_topic_1", groupId = "springboot-kafka-group")
    public void consumeMessage(String message) {
        // Process the consumed message
        log.info("📩 消费到 Kafka 消息：{}", message);
        // Business logic: e.g., persist to database, print, call other services, etc.
        System.out.println("处理消息：" + message);
    }


    @KafkaListener(topics = "user_topic_2", groupId = "springboot-kafka-group")
    public void consumeUserMessage(UserMessage userMessage) {
        log.info("消费到用户消息：{}", userMessage);
    }
}