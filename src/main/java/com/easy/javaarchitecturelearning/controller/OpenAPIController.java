package com.easy.javaarchitecturelearning.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenAPIController {

    @GetMapping("/index")
    public String index(){
        return "Hello World!";
    }
}
