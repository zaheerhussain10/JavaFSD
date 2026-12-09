package com.wipro.spring.ai.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String askAI(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
    
    public String generateCode(String requirement) {
        return chatClient.prompt()
                .system("You are a Java expert.")
                .user("Generate Spring Boot code for: " + requirement)
                .call()
                .content();
    }
    
    
}