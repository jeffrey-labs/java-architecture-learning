package com.easy.javaarchitecturelearning.controller;

import com.easy.javaarchitecturelearning.error.OrderErrorCode;
import com.easy.javaarchitecturelearning.java_version.demo.case1.Order;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessTemplate;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessorFactory;
import com.easycoding.exception.BusinessException;
import org.springframework.web.bind.annotation.*;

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


    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        if (id <= 0) {
            // Use the default error message
            throw new BusinessException(OrderErrorCode.ORDER_NOT_FOUND);
        }
        // Or override the default error message
        // throw new BusinessException(OrderErrorCode.STOCK_NOT_ENOUGH, "Insufficient stock for SKU-1001");
        return new Order();
    }
}