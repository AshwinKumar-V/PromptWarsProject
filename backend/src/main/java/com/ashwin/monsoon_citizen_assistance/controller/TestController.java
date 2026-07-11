package com.ashwin.monsoon_citizen_assistance.controller;

import com.ashwin.monsoon_citizen_assistance.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/test") // Clearly separated testing route path
public class TestController {

    private final AiService aiService;

    public TestController(AiService aiService) {
        this.aiService = aiService;
    }

    // Pure connection verification route utilizing URL query parameters
    @GetMapping("/ai-connect")
    public Map<String, String> testAiConnection(
            @RequestParam(value = "prompt", defaultValue = "Respond with 'Connection Successful!'") String prompt) {

        String modelResponse = aiService.callModel(prompt);
        return Map.of("response", modelResponse);
    }
}
