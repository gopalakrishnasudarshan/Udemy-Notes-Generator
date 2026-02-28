package com.udemy.notesgenerator.service;

import com.udemy.notesgenerator.api.dto.NotesRequest;
import com.udemy.notesgenerator.api.dto.NotesResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesService {

        public NotesResponse generateNotes(NotesRequest request){
            String markdown = """
                    # Notes (Stub)
                    
                    This is a placeholder response.
                    Transcript length : %d characters
                    """.formatted(request.transcript().length());

            NotesResponse.NotesJson json = new NotesResponse.NotesJson(
                    "Notes (Stub)",
                    List.of("Placeholder summary item 1","Placeholder summary item 2"),
                    List.of(new NotesResponse.Section(
                            "Section 1 (Stub)",
                            List.of("Bullet 1", "Bullet 2"),
                            List.of("Example 1")
                    )),
                    List.of(new NotesResponse.KeyTerm("KeyTerm (Stub)", "Definition (Stub)")),
                    List.of("Question 1 (Stub)?")
            );
            return new NotesResponse(markdown, json);
        }
}
