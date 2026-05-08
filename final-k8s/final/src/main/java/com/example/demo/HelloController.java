package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final MessageRepository messageRepository;

    public HelloController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @GetMapping("/")
    public String home() {
        if (messageRepository.count() == 0) {
            messageRepository.save(new Message("Hello from MySQL and Spring Boot"));
        }
        return messageRepository.findAll().get(0).getText();
    }
}

