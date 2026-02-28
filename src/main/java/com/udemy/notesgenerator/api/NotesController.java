package com.udemy.notesgenerator.api;

import com.udemy.notesgenerator.api.dto.NotesRequest;
import com.udemy.notesgenerator.api.dto.NotesResponse;
import com.udemy.notesgenerator.service.NotesService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.BAD_REQUEST;

@RestController
@RequestMapping("/api")
public class NotesController {

    private final NotesService service;

    public NotesController(NotesService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/notes",
            consumes= MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public NotesResponse generate(@RequestBody NotesRequest request){

        if(request == null ||request.transcript() == null || request.transcript().isBlank()){
            throw new ResponseStatusException(BAD_REQUEST,"transcript must not be balnk");
        }
        return service.generateNotes(request);

    }
}
