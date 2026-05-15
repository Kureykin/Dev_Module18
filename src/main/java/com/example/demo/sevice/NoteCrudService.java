package com.example.demo.sevice;

import com.example.demo.entity.Note;
import com.example.demo.repository.NoteRepository;
import com.example.demo.request.*;
import com.example.demo.response.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NoteCrudService implements NoteService{
    @Autowired
    private NoteRepository repo;
    @Override
    public NoteGetResponse get() {
        return NoteGetResponse.get(repo.findAll());
    }
    @Override
    public NoteCreateResponse create(NoteCreateRequest request) {
        Note note = new Note(request.getTitle(), request.getContent());

        return NoteCreateResponse.create(repo.save(note).getId());
    }
    @Override
    public NoteUpdateResponse update(NoteUpdateRequest request) {
        Note note = repo.findById(request.getId()).get();

        note.updateTitle(request.getNewTitle());
        note.updateContent(request.getNewContent());

        return NoteUpdateResponse.update(repo.save(note));
    }
    @Override
    public NoteDeleteResponse delete(NoteDeleteRequest request) {
        Note note = repo.findById(request.getId()).get();
        repo.delete(note);
        return NoteDeleteResponse.delete(note);
    }
}
