package com.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.service.ChatAssistantService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ChatAssistantServiceImpl implements ChatAssistantService {

    private final RestTemplate restTemplate;

    @Value("${siliconflow.url}")
    private String siliconflowUrl;

    @Value("${siliconflow.key}")
    private String siliconflowKey;

    public ChatAssistantServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public JSONObject askQuestion(String question) {
        // 构建请求体
        JSONObject requestBody = new JSONObject();
        requestBody.put("prompt", question);
        requestBody.put("max_tokens", 1024);

        // 设置请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + siliconflowKey);

        // 发送 POST 请求
        HttpEntity<String> entity = new HttpEntity<>(requestBody.toJSONString(), headers);
        String response = restTemplate.postForObject(siliconflowUrl, entity, String.class);

        // 解析响应
        JSONObject jsonResponse = JSONObject.parseObject(response);
        return jsonResponse;
    }
}