package com.example.jobagent.controller;

import com.example.jobagent.tools.JobTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestAiController {

    private final ChatClient chatClient;
    private final JobTools jobTools;

    public TestAiController(ChatClient.Builder chatClientBuilder, JobTools jobTools) {
        this.chatClient = chatClientBuilder.build();
        this.jobTools = jobTools;
    }

    @GetMapping("/ai/test")
    public String test(@RequestParam(defaultValue = "你好，请用一句话介绍你自己") String message) {
        return chatClient.prompt()
                .tools(jobTools)
                .user(message)
                .call()
                .content();
    }
}