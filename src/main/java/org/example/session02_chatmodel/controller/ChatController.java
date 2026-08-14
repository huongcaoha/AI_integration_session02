package org.example.session02_chatmodel.controller;

import org.example.session02_chatmodel.service.ChatService;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {
//    private final ChatModel chatModel;
//
//    public ChatController(ChatModel chatModel) {
//        this.chatModel = chatModel;
//    }
    @Autowired
    private ChatService chatService;
    @GetMapping
    public Map<String, Object> handleChat(@RequestParam String chat){
        return chatService.handleChat(chat);
    }
}
