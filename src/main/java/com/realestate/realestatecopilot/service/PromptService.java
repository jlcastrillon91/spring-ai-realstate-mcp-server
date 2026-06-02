package com.realestate.realestatecopilot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class PromptService {

    private final ChatClient chatClient;
    private final ToolCallback[] tools;

    public PromptService(SyncMcpToolCallbackProvider toolCallbackProvider, ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.tools = toolCallbackProvider.getToolCallbacks();
    }

    public Flux<String> prompt(String userInput) {
        return chatClient
                .prompt()
                .toolCallbacks(this.tools)
                .user(userInput)
                .stream()
                .content();
    }
}