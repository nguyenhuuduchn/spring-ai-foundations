package com.example.assistant;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** The context starts without a running Ollama: the client connects only on the first call. */
@SpringBootTest
class AssistantApplicationTests {

    @Test
    void contextLoads() {
    }
}
