package com.easy.javaarchitecturelearning.kafka;



import com.easy.javaarchitecturelearning.mq.kafka.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class KafkaProducerTest {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Test
    public void testSendMessage() {
        // Send test messages
        for (int i = 0; i < 10; i++) {
            kafkaProducerService.sendMessageWithKey("test_topic_1", "2026-02-11 >>>> 测试消息 " + i);
        }
        // Wait for message sending to complete (prevent test from exiting early)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}