package com.easy.javaarchitecturelearning.java_version.java11;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Java11_Test01 {
    public static void main(String[] args) throws IOException, InterruptedException {

        long start  =  System.currentTimeMillis();
        System.out.println("start time: " + start);
        // 创建客户端
        HttpClient client = HttpClient.newHttpClient();

        // 构建请求
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/get"))
                .header("User-Agent", "Java11")
                .GET()
                .build();

        // 同步发送
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println("同步时间：" + (System.currentTimeMillis() -start));

        // 异步发送
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();
        System.out.println("异步时间：" + (System.currentTimeMillis() -start));
    }
}
