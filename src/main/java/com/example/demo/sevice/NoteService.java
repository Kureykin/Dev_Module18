package com.example.demo.sevice;

import com.example.demo.request.*;
import com.example.demo.response.*;


public interface NoteService {
    public NoteGetResponse get();
    public NoteCreateResponse create(NoteCreateRequest request);
    public NoteUpdateResponse update(NoteUpdateRequest request);
    public NoteDeleteResponse delete(NoteDeleteRequest request);
}
