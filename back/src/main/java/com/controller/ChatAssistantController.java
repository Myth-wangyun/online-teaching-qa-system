package com.controller;

import com.alibaba.fastjson.JSONObject;
import com.service.ChatAssistantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
public class ChatAssistantController {

    private final ChatAssistantService chatAssistantService;

    @Autowired
    public ChatAssistantController(ChatAssistantService chatAssistantService) {
        this.chatAssistantService = chatAssistantService;
    }

    @PostMapping("/ask")
    public JSONObject askQuestion(@RequestParam String question) {
        return chatAssistantService.askQuestion(question);
    }
}