package com.udemy.notesgenerator.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.udemy.notesgenerator.api.dto.NotesRequest;
import com.udemy.notesgenerator.api.dto.NotesResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

import java.util.List;

@Service
public class NotesService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public NotesService(ChatClient.Builder chatClientBuilder) {

        this.chatClient = chatClientBuilder.build();

        this.objectMapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public NotesResponse generateNotes(NotesRequest notesRequest) {

        final String transcript = notesRequest.transcript();

        //Asking LLM for strict Json Only- to match the NotesJson shape inside NotesResponse record.
        final String jsonText = callModelForNotesJson(transcript);

        //parse to existing record type
        NotesResponse.NotesJson notesJson = parseNoteJsonWithRepair(jsonText, transcript);
        String markdown = MarkDownRenderer.render(notesJson);

        return new NotesResponse(markdown, notesJson);


    }

    private NotesResponse.NotesJson parseNoteJsonWithRepair(String rawModelOutput, String transcript) {
        try {
            return readNotesJson(rawModelOutput);
        } catch (Exception firstFail) {
            String repaired = repairJson(rawModelOutput, transcript);
            try {
                return readNotesJson(repaired);
            } catch (Exception secondFail) {
                return fallbackJson(transcript, rawModelOutput);
            }
        }
    }

    private String callModelForNotesJson(String transcript) {
        String system = PromptTemplates.notesJsonSystemRules();
        String user = PromptTemplates.notesJsonUserPrompt(transcript);

        return chatClient.prompt()
                .system(system)
                .user(user)
                .call()
                .content();
    }

    private NotesResponse.NotesJson readNotesJson(String text) throws JsonProcessingException {

        String cleaned = JsonCleaning.extractFirstJsonObject(text);
        return objectMapper.readValue(cleaned, NotesResponse.NotesJson.class);
    }

    private String repairJson(String brokenOutput, String transcript) {

        String system = PromptTemplates.jsonRepairSystemRules();
        String user = PromptTemplates.jsonRepairUserPrompt(brokenOutput, transcript);

        return chatClient.prompt()
                .system(system)
                .user(user)
                .call()
                .content();

    }

    private NotesResponse.NotesJson fallbackJson(String transcript, String rawModelOutput) {

        return new NotesResponse.NotesJson(
                "Notes",
                List.of("The model output could not be parsed as a valid Json",
                        "Returning fallback notes. Try a shorter transcript or different prompt or model. "),
                List.of(new NotesResponse.Section(
                        "Transcript (fallback)",
                        List.of("Trnascript length: " + transcript.length() + " characters "),
                        List.of()

                )),
                List.of(),
                List.of("What are the top 3 key ideas in this lecture?")
        );
    }

}



