package com.easy.javaarchitecturelearning.mq.rocketmq;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * RocketMQ 消费者（集群模式：默认，同组消费者分摊消息）
 */
@Component
@ConditionalOnProperty(name = "app.mq.rocketmq.enabled", havingValue = "true")
@Slf4j
// 监听 Topic + Tag（* 表示所有Tag，demo-tag 表示指定Tag）
@RocketMQMessageListener(
        topic = RocketMQProducerService.TEST_TOPIC,
        consumerGroup = "demo-consumer-group",  // 必须与配置文件中 consumer.group 一致
        selectorExpression = "demo-tag",        // 消息过滤：只消费demo-tag的消息
        consumeMode = ConsumeMode.CONCURRENTLY, // 并发消费（默认）
        messageModel = MessageModel.CLUSTERING // 集群模式（默认）
)
public class RocketMQClusterConsumer implements RocketMQListener<String> {

    @Override
    public void onMessage(String message) {
        try {
            // 1. 处理业务逻辑（如入库、调用接口等）
            log.info("📩 集群消费消息 | 内容：{}", message);

            // 2. 若需手动确认（默认自动确认，如需手动需修改配置）：
            // RocketMQ 自动确认模式下，抛异常则触发重试；无异常则确认消费成功
            // 手动确认需自定义 Consumer 配置，见下方扩展
        } catch (Exception e) {
            log.error(" 集群消费失败 | 内容：{} | 原因：{}", message, e.getMessage(), e);
            // 抛异常触发重试（默认重试16次，可配置）
            throw new RuntimeException("消费失败，触发重试", e);
        }
    }
}

