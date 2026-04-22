package com.service;

import com.alibaba.fastjson.JSONObject;

public interface ChatAssistantService {
    JSONObject askQuestion(String question);
}