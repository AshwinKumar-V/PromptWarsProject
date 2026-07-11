package com.ashwin.monsoon_citizen_assistance.service;

import org.springframework.ai.chat.prompt.Prompt;

public interface AiService {
    String callModel(String rawPrompt);
    String callModelStructured(Prompt structuredPrompt);
}
