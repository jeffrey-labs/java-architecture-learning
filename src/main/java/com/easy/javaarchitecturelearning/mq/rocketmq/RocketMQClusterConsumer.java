package com.easy.javaarchitecturelearning.mq.rocketmq;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * RocketMQ consumer (clustering mode: default, consumers in the same group share messages)
 */
@Component
@ConditionalOnProperty(name = "app.mq.rocketmq.enabled", havingValue = "true")
@Slf4j
// Listen to Topic + Tag (* means all tags, demo-tag means a specific tag)
@RocketMQMessageListener(
        topic = RocketMQProducerService.TEST_TOPIC,
        consumerGroup = "demo-consumer-group",  // Must match consumer.group in the config file
        selectorExpression = "demo-tag",        // Message filtering: only consume messages with demo-tag
        consumeMode = ConsumeMode.CONCURRENTLY, // Concurrent consumption (default)
        messageModel = MessageModel.CLUSTERING // Clustering mode (default)
)
public class RocketMQClusterConsumer implements RocketMQListener<String> {

    @Override
    public void onMessage(String message) {
        try {
            // 1. Handle business logic (e.g., persist to database, call APIs, etc.)
            log.info("📩 集群消费消息 | 内容：{}", message);

            // 2. For manual acknowledgment (auto-ack by default; change config for manual ack):
            // In RocketMQ auto-ack mode, throwing an exception triggers a retry; no exception acknowledges success
            // Manual acknowledgment requires custom Consumer configuration (see extension below)
        } catch (Exception e) {
            log.error(" 集群消费失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
            // Throw an exception to trigger a retry (retries 16 times by default, configurable)
            throw new RuntimeException("消费失败，触发重试", e);
        }
    }
}

