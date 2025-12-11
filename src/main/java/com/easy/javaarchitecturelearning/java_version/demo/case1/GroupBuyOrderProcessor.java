package com.easy.javaarchitecturelearning.java_version.demo.case1;

import org.springframework.stereotype.Service;

@Service
@OrderType("GROUP_BUY")
public class GroupBuyOrderProcessor extends OrderProcessTemplate {

    @Override
    protected void doPayment(Order order) {
        System.out.println("groupon 💰 团购支付：需满10人成团");
    }

    @Override
    protected void doShipping(Order order) {
        System.out.println("🚛 团购发货：统一物流中心发出");
    }
}