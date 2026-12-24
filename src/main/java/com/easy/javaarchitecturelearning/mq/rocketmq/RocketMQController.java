package com.easy.javaarchitecturelearning.mq.rocketmq;

import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.client.producer.SendResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Test endpoints: send RocketMQ messages
 */
@RestController
@ConditionalOnProperty(name = "app.mq.rocketmq.enabled", havingValue = "true")
@RequiredArgsConstructor
public class RocketMQController {

    private final RocketMQProducerService producerService;

    // Sync send endpoint: http://localhost:8080/sendSync?message=hello+sync
    @GetMapping("/sendSync")
    public String sendSync(@RequestParam String message) {
        SendResult result = producerService.sendSyncMessage(message);
        return "同步发送成功，消息ID：" + result.getMsgId();
    }

    // Async send endpoint: http://localhost:8080/sendAsync?message=hello+async
    @GetMapping("/sendAsync")
    public String sendAsync(@RequestParam String message) {
        producerService.sendAsyncMessage(message);
        return "异步发送请求已提交，内容：" + message;
    }

    // One-way send endpoint: http://localhost:8080/sendOneWay?message=hello+oneway
    @GetMapping("/sendOneWay")
    public String sendOneWay(@RequestParam String message) {
        producerService.sendOneWayMessage(message);
        return "单向发送完成，内容：" + message;
    }
}