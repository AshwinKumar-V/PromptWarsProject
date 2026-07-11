package com.ashwin.prompt_wars_project.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class CookingAiServiceImpl implements CookingAiService {

    private final ChatModel chatModel;

    // Spring AI automatically wires the Google Gemini ChatModel instance
    public CookingAiServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public String getHelloWorld() {
        return chatModel.call("Say 'Hello World from Gemini Free Tier!' exactly as written.");
    }
}
