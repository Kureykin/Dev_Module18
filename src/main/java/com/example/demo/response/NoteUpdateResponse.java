package com.example.demo.response;

import com.example.demo.entity.Note;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NoteUpdateResponse {
    private Note newNote;

    public static NoteUpdateResponse update(Note note) {
        return builder().newNote(note).build();
    }
}
