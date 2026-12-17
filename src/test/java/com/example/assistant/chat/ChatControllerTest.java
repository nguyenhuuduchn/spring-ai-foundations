package com.example.assistant.chat;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;

import static org.assertj.core.api.Assertions.assertThat;

/** Runs without Ollama: a fake ChatModel records the prompt and returns a fixed answer. */
class ChatControllerTest {

    @Test
    void sendsSystemAndUserMessagesAndReturnsTheAnswer() {
        AtomicReference<Prompt> seen = new AtomicReference<>();
        ChatModel fake = prompt -> {
            seen.set(prompt);
            return new ChatResponse(List.of(new Generation(new AssistantMessage("42 units in HAN"))));
        };

        ChatController controller = new ChatController(ChatClient.builder(fake));
        ChatController.ChatReply reply = controller.chat(new ChatController.ChatRequest("How many SKU-001 in HAN?"));

        assertThat(reply.answer()).isEqualTo("42 units in HAN");
        assertThat(seen.get().getSystemMessage().getText()).contains("StockFlow warehouse assistant");
        assertThat(seen.get().getUserMessage().getText()).isEqualTo("How many SKU-001 in HAN?");
    }
}
