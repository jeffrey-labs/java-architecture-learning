package com.easy.javaarchitecturelearning.mq.rocketmq;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.apache.rocketmq.spring.support.RocketMQHeaders;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * RocketMQ producer service
 * Includes: synchronous send, asynchronous send, and one-way send
 */
@Service
@ConditionalOnProperty(name = "app.mq.rocketmq.enabled", havingValue = "true")
@Slf4j
@RequiredArgsConstructor
public class RocketMQProducerService {

    // Inject the official RocketMQTemplate wrapper (core)
    private final RocketMQTemplate rocketMQTemplate;

    // Test topic (custom, no manual creation needed; auto-created on send)
    public static final String TEST_TOPIC = "demo-test-topic";

    /**
     * Method 1: Synchronous send (blocks waiting for result, suitable for critical messages like orders)
     */
    public SendResult sendSyncMessage(String message) {
        try {
            // Build message (can add custom message ID, tag, etc.)
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    // Add unique message ID (for idempotency and tracing)
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // Synchronous send: topic:tag (tag is optional, used for message filtering)
            SendResult result = rocketMQTemplate.syncSend(TEST_TOPIC + ":demo-tag", msg);
            log.info("✅ 同步发送成功 | 消息ID：{} | 状态：{} | 内容：{}",
                    result.getMsgId(), result.getSendStatus(), message);
            return result;
        } catch (Exception e) {
            log.error(" 同步发送失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
            throw new RuntimeException("同步发送消息失败", e);
        }
    }

    /**
     * Method 2: Asynchronous send (non-blocking, handles result via callback, suitable for high-concurrency scenarios)
     */
    public void sendAsyncMessage(String message) {
        try {
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // Asynchronous send: pass SendCallback to handle the result
            rocketMQTemplate.asyncSend(TEST_TOPIC + ":demo-tag", msg, new SendCallback() {
                @Override
                public void onSuccess(SendResult sendResult) {
                    log.info("✅ 异步发送成功 | 消息ID：{} | 内容：{}",
                            sendResult.getMsgId(), message);
                }

                @Override
                public void onException(Throwable e) {
                    log.error(" 异步发送失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
                }
            });
        } catch (Exception e) {
            log.error(" 异步发送初始化失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
        }
    }

    /**
     * Method 3: One-way send (no callback, no delivery guarantee, suitable for non-critical messages like logs/tracking)
     */
    public void sendOneWayMessage(String message) {
        try {
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // One-way send: no return value, does not care about the result
            rocketMQTemplate.sendOneWay(TEST_TOPIC + ":demo-tag", msg);
            log.info("📤 单向发送完成 | 内容：{}", message);
        } catch (Exception e) {
            log.error(" 单向发送失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
        }
    }
}