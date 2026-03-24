package com.mukul.chatbot.controller;

import com.mukul.chatbot.model.MessageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebhookController {

    @PostMapping("/webhook")
    public String handleMessage(@RequestBody MessageRequest request) {

        String incomingMessage = request.getMessage();
        System.out.println("Received message: " + incomingMessage);

        if (incomingMessage.equalsIgnoreCase("Hi")) {
            return "Hello";
        } else if (incomingMessage.equalsIgnoreCase("Bye")) {
            return "Goodbye";
        } else {
            return "Unknown message";
        }
    }
}