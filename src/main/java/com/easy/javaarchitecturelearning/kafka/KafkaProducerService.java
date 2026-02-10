package com.easy.javaarchitecturelearning.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;


@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaProducerService {

    // 泛型适配：支持 String/自定义对象
    private final KafkaTemplate<String, Object> kafkaTemplate;



    private static final String DEFAULT_TOPIC = "test_topic_1";

    /**
     * 发送简单字符串消息
     */
    public void sendMessage(String message) {
        kafkaTemplate.send(DEFAULT_TOPIC, message);
        System.out.println("生产者发送消息: " + message);
    }

    /**
     * 发送对象消息
     */
    public void sendUserMessage(UserMessage user) {
        kafkaTemplate.send(DEFAULT_TOPIC, user);
        System.out.println("生产者发送用户对象: " + user);
    }

    /**
     * 发送指定 Key 的消息（用于分区路由）
     */
    public void sendMessageWithKey(String key, String message) {
        kafkaTemplate.send(DEFAULT_TOPIC, key, message);
        System.out.println("生产者发送消息 [Key: " + key + "] [Value: " + message + "]");
    }

    /**
     * 发送消息并获取发送结果（异步回调）
     */
//    public void sendMessageWithCallback(String message) {
//        kafkaTemplate.send(DEFAULT_TOPIC, message)
//                .addCallback(
//                        success -> System.out.println("消息发送成功: " + message),
//                        failure -> System.err.println("消息发送失败: " + failure.getMessage())
//                );
//    }


    /**
     * 异步发送（带回调，核心推荐）
     */
//    public void sendAsync(String topic, Object message) {
//        // 1. 发送消息，获取异步结果
//        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, message);
//
//        // 2. 回调处理（显式实现接口，无版本兼容问题）
//        future.addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
//            @Override
//            public void onSuccess(SendResult<String, Object> result) {
//                // 成功：打印分区、偏移量（便于排查）
//                log.info("✅ 消息发送成功 | 主题：{} | 内容：{} | 分区：{} | 偏移量：{}",
//                        topic, message,
//                        result.getRecordMetadata().partition(),
//                        result.getRecordMetadata().offset());
//            }
//
//            @Override
//            public void onFailure(Throwable ex) {
//                // 失败：记录详细异常（生产环境建议接入告警）
//                log.error("❌ 消息发送失败 | 主题：{} | 内容：{} | 原因：{}",
//                        topic, message, ex.getMessage(), ex);
//            }
//        });
//    }

    /**
     * 同步发送（阻塞等待结果，适合关键消息）
     */
//    public void sendSync(String topic, Object message) {
//        try {
//            // get() 阻塞等待发送结果
//            SendResult<String, Object> result = kafkaTemplate.send(topic, message).get();
//            log.info("✅ 同步发送成功 | 主题：{} | 偏移量：{}", topic, result.getRecordMetadata().offset());
//        } catch (Exception e) {
//            log.error("❌ 同步发送失败 | 原因：{}", e.getMessage(), e);
//            // 生产环境：抛出业务异常/重试
//            throw new RuntimeException("消息发送失败", e);
//        }
//    }

    /**
     * 批量发送（手动攒批，提升吞吐量）
     */
//    public void sendBatch(String topic, Iterable<Object> messages) {
//        // 批量发送多条消息
//        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, messages);
//        future.addCallback(
//                result -> log.info("✅ 批量发送成功 | 主题：{} | 条数：{}", topic, messages.spliterator().getExactSizeIfKnown()),
//                ex -> log.error("❌ 批量发送失败 | 原因：{}", ex.getMessage())
//        );
//    }
}
