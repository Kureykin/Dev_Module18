package com.example.demo.request;

import lombok.Data;

@Data
public class NoteCreateRequest {
    private String title;
    private String content;
}
