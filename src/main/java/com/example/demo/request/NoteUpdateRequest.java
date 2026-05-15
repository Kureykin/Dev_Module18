package com.example.demo.request;

import lombok.Data;

@Data
public class NoteUpdateRequest {
    private Long id;
    private String newTitle;
    private String newContent;
}
