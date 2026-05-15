package com.example.demo.response;

import com.example.demo.request.NoteCreateRequest;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NoteCreateResponse {
    private Long createdId;

    public static NoteCreateResponse create(Long id) {
        return builder().createdId(id).build();
    }
}
