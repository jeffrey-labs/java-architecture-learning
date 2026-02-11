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
        // 发送 3 条测试消息
        for (int i = 0; i < 10; i++) {
            kafkaProducerService.sendMessageWithKey("test_topic_1", "2026-02-11 >>>> 测试消息 " + i);
        }
        // 等待消息发送完成（避免测试提前结束）
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}