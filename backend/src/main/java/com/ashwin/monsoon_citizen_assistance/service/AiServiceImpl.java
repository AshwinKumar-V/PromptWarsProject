package com.ashwin.monsoon_citizen_assistance.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService {

    private final ChatModel chatModel;

    // Spring AI automatically injects the active Google GenAI ChatModel bean
    public AiServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public String callModel(String rawPrompt) {
        return chatModel.call(rawPrompt);
    }

    @Override
    public String callModelStructured(Prompt structuredPrompt) {
        return chatModel.call(structuredPrompt).getResult().getOutput().getText();
    }
}
