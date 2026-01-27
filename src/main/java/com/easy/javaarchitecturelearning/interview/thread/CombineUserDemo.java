package com.easy.javaarchitecturelearning.interview.thread;
/**
 * CombineUserDemo
 *
 * */
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 实战场景：线程池处理请求 + ThreadLocal存储请求追踪ID
 */
public class CombineUserDemo {
    // ThreadLocal存储请求追踪ID（全链路追踪）
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    // 请求处理任务
    static class RequestHandlerTask implements Runnable {
        private final String requestId;
        private final String traceId;

        public RequestHandlerTask(String requestId, String traceId) {
            this.requestId = requestId;
            this.traceId = traceId;
        }

        @Override
        public void run() {
            try {
                // 设置追踪ID
                TRACE_ID.set(traceId);
                // 模拟处理请求（Controller → Service → DAO）
                processRequest();
            } finally {
                // 必须移除，避免内存泄漏
                TRACE_ID.remove();
            }
        }

        // 模拟Service层
        private void processRequest() {
            System.out.println("线程[" + Thread.currentThread().getName() + "]处理请求[" + requestId + "]，追踪ID：" + TRACE_ID.get());
            // 模拟DAO操作
            queryDB();
        }

        // 模拟DAO层
        private void queryDB() {
            System.out.println("线程[" + Thread.currentThread().getName() + "]执行DB操作，追踪ID：" + TRACE_ID.get());
        }
    }

    public static void main(String[] args) {
        // 1. 创建业务线程池
        ExecutorService requestThreadPool = new ThreadPoolExecutor(
                3, 5, 60, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(5),
                new ThreadFactory() {
                    private final AtomicInteger num = new AtomicInteger(1);
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r, "RequestHandler-" + num.getAndIncrement());
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy()
        );

        // 2. 提交10个请求任务（多线程异步处理）
        for (int i = 1; i <= 10; i++) {
            String requestId = "REQ_" + i;
            String traceId = "TRACE_" + System.currentTimeMillis() + "_" + i;
            requestThreadPool.execute(new RequestHandlerTask(requestId, traceId));
        }

        // 3. 关闭线程池
        requestThreadPool.shutdown();
    }
}
