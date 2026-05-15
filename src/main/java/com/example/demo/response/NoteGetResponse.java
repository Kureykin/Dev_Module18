package com.example.demo.response;

import com.example.demo.entity.Note;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class NoteGetResponse {
    private List<Note> notes;

    public static NoteGetResponse get(List<Note> noteList) {
        return builder().notes(noteList).build();
    }
}
