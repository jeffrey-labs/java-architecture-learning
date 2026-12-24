package com.easy.javaarchitecturelearning.java_version.demo.case1;

// Abstract template class (does not need @Component)
public abstract class OrderProcessTemplate {

    // Template method: final prevents subclasses from overriding the workflow structure
    public final void processOrder(Order order) {
        validateOrder(order);
        deductInventory(order);
        doPayment(order);      // Abstract method: implemented by subclasses
        doShipping(order);     // Abstract method: implemented by subclasses
    }

    // Common step (can be overridden by subclasses, though generally discouraged)
    protected void validateOrder(Order order) {
        if (order == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("订单无效");
        }
        System.out.println("✅ 订单校验通过");
    }

    protected void deductInventory(Order order) {
        System.out.println("📦 扣减库存: " + order.getItems().size() + " 件");
    }

    // Abstract methods: implemented by subclasses
    protected abstract void doPayment(Order order);
    protected abstract void doShipping(Order order);
}
