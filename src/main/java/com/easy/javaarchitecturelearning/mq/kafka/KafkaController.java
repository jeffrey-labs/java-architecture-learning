package com.easy.javaarchitecturelearning.mq.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@Slf4j
public class KafkaController {

    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/test")
    public void test(@RequestBody String message){
        log.info("send message: {} ", message);
        kafkaProducerService.sendMessage(message);
    }
}
