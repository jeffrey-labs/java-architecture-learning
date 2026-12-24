package com.easy.javaarchitecturelearning.mq.kafka;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka 消费者
 */
@Component
@ConditionalOnProperty(name = "app.mq.kafka.enabled", havingValue = "true")
@Slf4j // 日志注解
public class KafkaConsumer {

    // 监听名为 "test_topic" 的 Topic（与生产者发送的 Topic 一致）
    @KafkaListener(topics = "test_topic_1", groupId = "springboot-kafka-group")
    public void consumeMessage(String message) {
        // 处理消费到的消息
        log.info("📩 消费到 Kafka 消息：{}", message);
        // 业务逻辑：如入库、打印、调用其他服务等
        System.out.println("处理消息：" + message);
    }


    @KafkaListener(topics = "user_topic_2", groupId = "springboot-kafka-group")
    public void consumeUserMessage(UserMessage userMessage) {
        log.info("消费到用户消息：{}", userMessage);
    }
}