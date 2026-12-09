package com.wipro.spring.ai.restcontroller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.spring.ai.service.AIService;

@RestController
@RequestMapping("/ai")
public class AIRestController {

    private final AIService aiService;

    public AIRestController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return aiService.askAI(prompt);
    }
    
    
    
    @GetMapping("/generate")
    public String generateCode(@RequestParam String requirement) {
        return aiService.generateCode(requirement);
    }
    
}