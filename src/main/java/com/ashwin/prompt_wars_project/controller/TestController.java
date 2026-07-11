package com.ashwin.prompt_wars_project.controller;

import com.ashwin.prompt_wars_project.service.CookingAiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai")
public class TestController {

    private final CookingAiService cookingAiService;

    public TestController(CookingAiService cookingAiService) {
        this.cookingAiService = cookingAiService;
    }

    @GetMapping("/hello")
    public Map<String, String> sayHello() {
        String aiResponse = cookingAiService.getHelloWorld();
        return Map.of("response", aiResponse);
    }
}
