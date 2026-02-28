package com.udemy.notesgenerator.api.dto;

import java.util.List;

//this defines the response payload.
public record NotesResponse(
        String markdown, // human readable notes
        NotesJson json ) {


    public record NotesJson(
            String title,
            List<String> summary,
            List<Section> sections,
            List<KeyTerm> keyTerms,
            List<String> questions

    ) {
    }

    public record Section(
            String heading,
            List<String> bullets,
            List<String> examples
    ) {
    }

    public record KeyTerm(
            String term,
            String definition
    ) {
    }
}
