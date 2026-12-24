package com.easy.javaarchitecturelearning.java_version.java21;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/java21")
public class ThreadController {


    @GetMapping("/index")
    public void index(){
        HttpClient client = HttpClient.newHttpClient();
        CompletableFuture<HttpResponse<String>> future = client.sendAsync(null, HttpResponse.BodyHandlers.ofString());
        future.thenAccept(resp -> {
            System.out.println("Async status: " + resp.statusCode());
        }).join(); // or handle exceptionally
    }
}
