package com.udemy.notesgenerator.service;

import com.udemy.notesgenerator.api.dto.NotesResponse;

public  final class MarkDownRenderer {

    private MarkDownRenderer() {}

    public static String render(NotesResponse.NotesJson json) {

        StringBuilder builder = new StringBuilder();
        builder.append("# ").append(nullToFallback(json.title(), "Notes")).append("\n\n");

        if(json.summary() != null && !json.summary().isEmpty()) {
            builder.append("## Summary\n");
            for(String s : json.summary()) {

                if(isBlank(s)) continue;
                builder.append("- ").append(s.trim()).append("\n");
            }
            builder.append("\n");
        }

        if(json.sections() != null && !json.sections().isEmpty()) {
            builder.append("## Sections\n");
            for(NotesResponse.Section section : json.sections()) {
                String heading = (section != null)? section.heading():null;
                builder.append("### ").append(nullToFallback(heading, "Section")).append("\n");

                if(section != null && section.bullets() != null ){
                    for(String b: section.bullets()){
                        if(isBlank(b)) continue;
                        builder.append("- ").append(b).append("\n");
                    }
                }
                if(section != null && section.examples() != null && !section.examples().isEmpty()){
                    builder.append("\n**Examples**\n");
                    for(String ex : section.examples()){
                        if(isBlank(ex)) continue;
                        builder.append("- ").append(ex.trim()).append("\n");
                    }
                }
                builder.append("\n");


            }
        }
        if(json.keyTerms() != null && !json.keyTerms().isEmpty()){
            builder.append("## Key Terms\n");
            for(NotesResponse.KeyTerm kt : json.keyTerms()){

                if(kt == null || isBlank(kt.term())) continue;
                builder.append("- **").append(kt.term().trim()).append("**:")
                        .append(nullToFallback(kt.definition(), "")).append("\n");
            }
            builder.append("\n");

        }
        if(json.questions() != null && !json.questions().isEmpty()){
            builder.append("## Questions\n");
            for(String q : json.questions()){
                if(isBlank(q)) continue;
                builder.append("- ").append(q.trim()).append("\n");
            }
            builder.append("\n");
        }

        return builder.toString();
    }

    private static String nullToFallback(String s, String fallback) {

        return (s == null || s.isBlank()) ? fallback : s;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isEmpty();
    }
}
