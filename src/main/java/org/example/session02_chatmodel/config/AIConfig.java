package org.example.session02_chatmodel.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AIConfig {
    @Bean
    @Primary
    public ChatModel ollamaChatModel(OpenAiChatModel openAiChatModel){
        return openAiChatModel;
    }
}
