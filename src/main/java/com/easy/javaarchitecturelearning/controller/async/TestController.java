package com.easy.javaarchitecturelearning.controller.async;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;

@RestController
public class TestController {

    private final RestTemplate restTemplate;

    @Autowired
    public TestController(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public CompletableFuture<String> test(){
        return CompletableFuture.supplyAsync(() ->{
            return restTemplate.getForObject(null,String.class);
        });
    }

    public String getMessage(){
        return "tttt";
    }
}
