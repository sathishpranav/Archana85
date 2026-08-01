package com.example.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloWorldController {

    @GetMapping("/")
    public String hello() {
        return "Hello, Sathish — Spring Boot Web Service Phase 1!";
    }

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of("status", "running", "version", "phase 1");
    }

    @GetMapping("/info")
    public String info() {
        return "This is a demo Spring Boot service.";
    }
}
