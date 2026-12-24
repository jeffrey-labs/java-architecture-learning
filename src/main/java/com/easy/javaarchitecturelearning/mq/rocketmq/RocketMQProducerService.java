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
 * RocketMQ 生产者服务
 * 包含：同步发送、异步发送、单向发送
 */
@Service
@ConditionalOnProperty(name = "app.mq.rocketmq.enabled", havingValue = "true")
@Slf4j
@RequiredArgsConstructor
public class RocketMQProducerService {

    // 注入官方封装的 RocketMQTemplate（核心）
    private final RocketMQTemplate rocketMQTemplate;

    // 测试 Topic（自定义，无需手动创建，发送时自动创建）
    public static final String TEST_TOPIC = "demo-test-topic";

    /**
     * 方式1：同步发送（阻塞等待结果，适合关键消息如订单）
     */
    public SendResult sendSyncMessage(String message) {
        try {
            // 构建消息（可添加自定义消息ID、标签等）
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    // 添加唯一消息ID（用于幂等、追踪）
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // 同步发送：topic:tag（tag可选，用于消息过滤）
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
     * 方式2：异步发送（非阻塞，回调处理结果，适合高并发场景）
     */
    public void sendAsyncMessage(String message) {
        try {
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // 异步发送：传入 SendCallback 处理结果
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
     * 方式3：单向发送（无回调，不保证送达，适合日志/埋点等非关键消息）
     */
    public void sendOneWayMessage(String message) {
        try {
            Message<String> msg = MessageBuilder
                    .withPayload(message)
                    .setHeader(RocketMQHeaders.KEYS, UUID.randomUUID().toString())
                    .build();

            // 单向发送：无返回值，不关心结果
            rocketMQTemplate.sendOneWay(TEST_TOPIC + ":demo-tag", msg);
            log.info("📤 单向发送完成 | 内容：{}", message);
        } catch (Exception e) {
            log.error(" 单向发送失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
        }
    }
}