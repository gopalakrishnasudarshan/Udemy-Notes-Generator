package com.udemy.notesgenerator.controller;

import com.udemy.notesgenerator.dto.ChatRequest;
import com.udemy.notesgenerator.dto.ChatResponse;
import com.udemy.notesgenerator.dto.NotesRequest;
import com.udemy.notesgenerator.dto.NotesResponse;
import com.udemy.notesgenerator.service.ChatService;
import com.udemy.notesgenerator.service.NotesService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.awt.*;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final NotesService notesService;
    private final ChatService chatService;

    public ChatController(NotesService notesService, ChatService chatService) {
        this.notesService = notesService;
        this.chatService = chatService;
    }

    @PostMapping(
            value = "/chat/start",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public NotesResponse startChat(@RequestBody NotesRequest request) {

        if (request == null || request.transcript() == null || request.transcript().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "transcript must not be blank");
        }

        NotesResponse notesResponse = notesService.generateNotes(request);
        chatService.injectNotes(notesResponse.markdown());
        return notesResponse;
    }

    @PostMapping(
            value = "/chat/message",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ChatResponse sendMessage(@RequestBody ChatRequest request) {

        if (request == null || request.message() == null || request.message().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "transcript must not be blank");
        }

        return new ChatResponse(chatService.chat(request.message()));

    }




}
