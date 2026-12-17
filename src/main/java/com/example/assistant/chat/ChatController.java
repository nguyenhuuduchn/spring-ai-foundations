package com.example.assistant.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Smallest possible round trip to the model. Each video builds on this:
 * structured output (W14), tools (W15), memory (W16), RAG (W17-W18), advisors (W19).
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are the StockFlow warehouse assistant. Answer briefly.")
                .build();
    }

    @PostMapping
    public ChatReply chat(@RequestBody ChatRequest request) {
        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();
        return new ChatReply(answer);
    }

    public record ChatRequest(String message) {
    }

    public record ChatReply(String answer) {
    }
}
