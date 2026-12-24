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
        // Create client
        HttpClient client = HttpClient.newHttpClient();

        // Build request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/get"))
                .header("User-Agent", "Java11")
                .GET()
                .build();

        // Synchronous send
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        System.out.println("同步时间：" + (System.currentTimeMillis() -start));

        // Asynchronous send
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();
        System.out.println("异步时间：" + (System.currentTimeMillis() -start));
    }
}
