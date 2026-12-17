# StockFlow Assistant: Spring AI Foundations

An AI assistant for the StockFlow warehouse, built one feature per video in the **Spring AI Foundations**
series. Each video has a git tag, so you can check out the code exactly as it was shown.

Stack: Spring Boot 4.2.0, Spring AI 2.1.0, Java 21, Ollama (local model, no API key), PostgreSQL + pgvector.

## How to run

Prerequisites: JDK 21+, Maven 3.9+, Docker.

```bash
docker compose up -d                                  # Ollama on 11434, Postgres + pgvector on 5433
docker compose exec ollama ollama pull llama3.2       # first time only (~2 GB)
mvn spring-boot:run                                   # app on http://localhost:8080
```

```bash
curl -H 'Content-Type: application/json' -X POST http://localhost:8080/api/chat \
  -d '{"message":"What can you help me with?"}'
```

### Tests

```bash
mvn verify     # no Ollama needed: tests use a fake ChatModel
```

## Upgrading Spring AI

Every Spring AI module comes from the BOM, so an upgrade is one line in `pom.xml`:

```xml
<spring-ai.version>2.1.0</spring-ai.version>
```

Bump it, run `mvn verify`, and fix any deprecation warnings.

## Series roadmap

| Week | Video | Tag |
|---|---|---|
| W13 | Spring AI in 10 Minutes: Your First ChatClient | `w13-chatclient` |
| W14 | Structured Output: Map LLM Answers to Java Records | `w14-structured-output` |
| W15 | Tool Calling: Let the LLM Call Your Spring Services | `w15-tool-calling` |
| W16 | Chat Memory: Conversations That Remember (PostgreSQL) | `w16-chat-memory` |
| W17 | RAG with pgvector: Ask Questions About Your Own Data | `w17-rag-pgvector` |
| W18 | Document Ingestion: Load PDFs and Docs into a Vector Store | `w18-ingestion` |
| W19 | Advisors: Logging, Guardrails and Retrieval in One Chain | `w19-advisors` |
| W20 | Switching Models (OpenAI, Anthropic, Ollama) with One Config | `w20-switch-models` |
| W21 | Spring AI + MCP Server: Expose Your Service to AI Agents | `w21-mcp-server` |
| W22 | MCP Client: Use External Tools from a Spring App | `w22-mcp-client` |
| W23 | Observability for LLM Calls: Tokens, Latency, Cost | `w23-observability` |
| W24 | Testing AI Features: Evaluators and Deterministic Tests | `w24-testing` |

Tags are added as each video is published.

## Need help with Spring Boot or Spring AI?

I help teams upgrade Spring Boot applications and add AI features to existing Spring services.

- LinkedIn: https://www.linkedin.com/in/duc-nguyen-huu-163b4510b/
- Upwork: https://www.upwork.com/freelancers/~0143a9efe7bb1c8377
