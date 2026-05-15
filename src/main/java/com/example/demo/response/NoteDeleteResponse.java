package com.example.demo.response;

import com.example.demo.entity.Note;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NoteDeleteResponse {
    private Note deletedNote;

    public static NoteDeleteResponse delete(Note note) {
        return builder().deletedNote(note).build();
    }
}
