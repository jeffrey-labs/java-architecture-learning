package com.easy.javaarchitecturelearning.controller;

import com.easy.javaarchitecturelearning.java_version.demo.case1.Order;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessTemplate;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessorFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderProcessorFactory processorFactory;

    public OrderController(OrderProcessorFactory processorFactory) {
        this.processorFactory = processorFactory;
    }

    @PostMapping("/orders")
    public String createOrder(@RequestParam String type) {
        Order order = new Order(); // Simplified
        OrderProcessTemplate processor = processorFactory.getProcessor(type);
        processor.processOrder(order);
        return "订单处理完成";
    }

    @GetMapping("/test")
    public String test(){
        return "hello world";
    }
}