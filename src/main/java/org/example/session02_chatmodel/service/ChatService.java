package org.example.session02_chatmodel.service;

import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatService {
    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public Map<String,Object> handleChat(String userChat){
        Prompt prompt = new Prompt(userChat);
        ChatResponse chatResponse = chatModel.call(prompt);
        Usage usage = chatResponse.getMetadata().getUsage();
        return Map.of("answer-reponse",chatResponse.getResult().getOutput().getText(),
                "token-input",usage.getPromptTokens(),
                "token-ouput" , usage.getCompletionTokens(),
                "total-usage-token" , usage.getPromptTokens() +  usage.getCompletionTokens()
                );
    }
}
