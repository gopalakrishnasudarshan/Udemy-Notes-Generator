# Udemy Notes Generator

A Spring Boot application that transforms lecture transcripts into structured study notes using AI, with a built-in conversational chat feature to ask follow-up questions about the generated notes.

---

## What it does

Paste any lecture transcript and the app generates:

- A concise summary
- Structured sections with bullet points
- Key terms with definitions
- Study questions

After generating notes, you can chat with an AI assistant that has full context of your notes — ask follow-up questions, request examples, or dive deeper into any topic.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 4, Java 17 |
| AI Orchestration | Spring AI 2.0.0-M1 |
| Conversational Memory | LangChain4j 0.36.2 |
| LLM Provider | Groq API — llama-3.1-8b-instant |
| Frontend | HTML, CSS, Vanilla JavaScript |
| Build Tool | Gradle |

---

## Architecture

The app runs a two-stage AI pipeline:

```
Transcript → PromptTemplates → Groq API (Spring AI)
           → JSON parsing → repair if needed → fallback if needed
           → MarkdownRenderer → NotesResponse (markdown + structured JSON)
```

For the chat feature:

```
Notes injected into LangChain4j memory
User question → LangChain4j ChatMemory → Groq API → Contextual reply
```

---

## Getting Started

### Prerequisites

- Java 17
- A free [Groq API key](https://console.groq.com)

### Setup

**1. Clone the repository**

```bash
git clone https://github.com/gopalakrishnasudarshan/Udemy-Notes-Generator.git
cd Udemy-Notes-Generator
```

**2. Set your Groq API key as an environment variable**

On Windows:
```
set GROQ_API_KEY=your_groq_api_key_here
```

On Mac/Linux:
```bash
export GROQ_API_KEY=your_groq_api_key_here
```

Or set it directly in IntelliJ via Run → Edit Configurations → Environment variables.

**3. Run the application**

```bash
./gradlew bootRun
```

**4. Open the app in your browser**

```
http://localhost:8081
```

---

## API Endpoints

### Generate Notes
```
POST /api/notes
Content-Type: application/json

{ "transcript": "your lecture text here" }
```

### Start a Chat Session (generates notes + loads them into memory)
```
POST /api/chat/start
Content-Type: application/json

{ "transcript": "your lecture text here" }
```

### Ask a Follow-up Question
```
POST /api/chat/message
Content-Type: application/json

{ "sessionId": "1", "message": "your question here" }
```

---

## Project Structure

```
src/main/java/com/udemy/notesgenerator/
├── controller/
│   ├── NotesController.java      — REST endpoint for note generation
│   └── ChatController.java       — REST endpoints for chat session
├── service/
│   ├── NotesService.java         — AI pipeline orchestration
│   ├── ChatService.java          — LangChain4j conversational memory
│   ├── PromptTemplates.java      — System and user prompt definitions
│   ├── JsonCleaning.java         — Extracts valid JSON from model output
│   └── MarkDownRenderer.java     — Converts NotesJson to markdown
└── dto/
    ├── NotesRequest.java         — Transcript input
    ├── NotesResponse.java        — Markdown + structured JSON output
    ├── ChatRequest.java          — Chat message input
    └── ChatResponse.java         — AI reply output

src/main/resources/
├── static/
│   └── index.html                — Frontend (served at http://localhost:8081)
└── application.yaml              — App configuration
```

---

## Resilience Pattern

The note generation pipeline has three layers of resilience:

1. **First attempt** — parse the model's JSON output directly
2. **Repair attempt** — if parsing fails, send the broken output back to the AI for repair
3. **Fallback** — if repair also fails, return a graceful fallback response with the raw transcript length

---

## Screenshots

> Paste transcript → Generate Notes → Chat about your notes

![App Screenshot](screenshot.png)

---

## License

MIT
