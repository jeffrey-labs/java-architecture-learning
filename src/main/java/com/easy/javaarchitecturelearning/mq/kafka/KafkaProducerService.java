package com.easy.javaarchitecturelearning.mq.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaProducerService {

    // Generic type support: supports String and custom objects
    private final KafkaTemplate<String, Object> kafkaTemplate;



    private static final String DEFAULT_TOPIC = "test_topic_1";

    /**
     * Send a simple string message
     */
    public void sendMessage(String message) {
        kafkaTemplate.send(DEFAULT_TOPIC, message);
        System.out.println("生产者发送消息: " + message);
    }

    /**
     * Send an object message
     */
    public void sendUserMessage(UserMessage user) {
        kafkaTemplate.send(DEFAULT_TOPIC, user);
        System.out.println("生产者发送用户对象: " + user);
    }

    /**
     * Send a message with a specific key (for partition routing)
     */
    public void sendMessageWithKey(String key, String message) {
        kafkaTemplate.send(DEFAULT_TOPIC, key, message);
        System.out.println("生产者发送消息 [Key: " + key + "] [Value: " + message + "]");
    }

    /**
     * Send a message and obtain the send result (asynchronous callback)
     */
//    public void sendMessageWithCallback(String message) {
//        kafkaTemplate.send(DEFAULT_TOPIC, message)
//                .addCallback(
//                        success -> System.out.println("Message sent successfully: " + message),
//                        failure -> System.err.println("Failed to send message: " + failure.getMessage())
//                );
//    }


    /**
     * Asynchronous send (with callback, recommended)
     */
//    public void sendAsync(String topic, Object message) {
//        // 1. Send message and get the async result
//        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, message);
//
//        // 2. Callback handling (explicit interface implementation, no version compatibility issues)
//        future.addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
//            @Override
//            public void onSuccess(SendResult<String, Object> result) {
//                // Success: log partition and offset (helpful for troubleshooting)
//                log.info("✅ Message sent successfully | topic: {} | content: {} | partition: {} | offset: {}",
//                        topic, message,
//                        result.getRecordMetadata().partition(),
//                        result.getRecordMetadata().offset());
//            }
//
//            @Override
//            public void onFailure(Throwable ex) {
//                // Failure: log detailed exception (recommended to integrate alerting in production)
//                log.error("❌ Failed to send message | topic: {} | content: {} | reason: {}",
//                        topic, message, ex.getMessage(), ex);
//            }
//        });
//    }

    /**
     * Synchronous send (blocks waiting for result, suitable for critical messages)
     */
//    public void sendSync(String topic, Object message) {
//        try {
//            // get() blocks waiting for the send result
//            SendResult<String, Object> result = kafkaTemplate.send(topic, message).get();
//            log.info("✅ Sync send succeeded | topic: {} | offset: {}", topic, result.getRecordMetadata().offset());
//        } catch (Exception e) {
//            log.error("❌ Sync send failed | reason: {}", e.getMessage(), e);
//            // Production: throw business exception or retry
//            throw new RuntimeException("Failed to send message", e);
//        }
//    }

    /**
     * Batch send (manual batching to improve throughput)
     */
//    public void sendBatch(String topic, Iterable<Object> messages) {
//        // Send multiple messages in batch
//        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, messages);
//        future.addCallback(
//                result -> log.info("✅ Batch send succeeded | topic: {} | count: {}", topic, messages.spliterator().getExactSizeIfKnown()),
//                ex -> log.error("❌ Batch send failed | reason: {}", ex.getMessage())
//        );
//    }
}
