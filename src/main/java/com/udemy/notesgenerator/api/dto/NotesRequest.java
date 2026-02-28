package com.udemy.notesgenerator.api.dto;

// this class represents what the client sends to the backend ,
// that is , the transcript text
public record NotesRequest(String transcript) {

}
