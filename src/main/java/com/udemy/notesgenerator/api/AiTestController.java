package com.udemy.notesgenerator.api;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AiTestController {

    private final ChatModel chatModel;

    public AiTestController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @PostMapping("/test")
    public String test(@RequestBody String prompt) {
       return chatModel.call(
               new UserMessage(prompt));
    }
}
