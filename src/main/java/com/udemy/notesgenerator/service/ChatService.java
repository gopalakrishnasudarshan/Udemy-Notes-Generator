package com.udemy.notesgenerator.service;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    interface NotesAssistant {
        @SystemMessage("""
                You are a helpful study assistant.
                                The user has just generated study notes and wants to ask questions about them.
                                Be concise, clear and helpful.
                """)
        String chat(String userMessage);
    }

    private final NotesAssistant notesAssistant;

    public ChatService(@Value("${spring.ai.openai.api-key}") String apiKey,
                       @Value("${spring.ai.openai.base-url}") String baseUrl) {

        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .baseUrl("https://api.groq.com/openai/v1")
                .modelName("llama-3.1-8b-instant")
                .temperature(0.7)
                .build();

        this.notesAssistant = AiServices.builder(NotesAssistant.class)
                .chatLanguageModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .build();

    }
    public String chat(String userMessage) {
        return notesAssistant.chat(userMessage);
    }

    public void injectNotes(String markdown){
        notesAssistant.chat("Here are the study notes we will be discussing:\n\n" + markdown);
    }
}
