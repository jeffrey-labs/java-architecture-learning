package com.easy.javaarchitecturelearning.interview.thread;
/**
 * CombineUserDemo
 *
 * */
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Real-world scenario: handling requests with a thread pool + storing request trace IDs in ThreadLocal
 */
public class CombineUserDemo {
    // ThreadLocal stores the request trace ID (distributed end-to-end tracing)
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    // Request handling task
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
                // Set trace ID
                TRACE_ID.set(traceId);
                // Simulate request processing (Controller -> Service -> DAO)
                processRequest();
            } finally {
                // Must remove to avoid memory leaks
                TRACE_ID.remove();
            }
        }

        // Simulate Service layer
        private void processRequest() {
            System.out.println("线程[" + Thread.currentThread().getName() + "]处理请求[" + requestId + "]，追踪ID：" + TRACE_ID.get());
            // Simulate DAO operation
            queryDB();
        }

        // Simulate DAO layer
        private void queryDB() {
            System.out.println("线程[" + Thread.currentThread().getName() + "]执行DB操作，追踪ID：" + TRACE_ID.get());
        }
    }

    public static void main(String[] args) {
        // 1. Create business thread pool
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

        // 2. Submit 10 request tasks (asynchronous multithreaded processing)
        for (int i = 1; i <= 10; i++) {
            String requestId = "REQ_" + i;
            String traceId = "TRACE_" + System.currentTimeMillis() + "_" + i;
            requestThreadPool.execute(new RequestHandlerTask(requestId, traceId));
        }

        // 3. Shut down the thread pool
        requestThreadPool.shutdown();
    }
}
