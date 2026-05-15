package com.example.demo.controller;

import com.example.demo.request.*;
import com.example.demo.response.*;
import com.example.demo.sevice.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/notes")
public class NoteController {
    @Autowired
    private NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @GetMapping
    public NoteGetResponse get() {
        return service.get();
    }
    @PostMapping("/note")
    public NoteCreateResponse create(@RequestBody NoteCreateRequest request) {
        return service.create(request);
    }
    @DeleteMapping("/note")
    public NoteDeleteResponse delete(@RequestBody NoteDeleteRequest request) {
        return service.delete(request);
    }
    @PutMapping("/note")
    public NoteUpdateResponse update (@RequestBody NoteUpdateRequest request) {
        return service.update(request);
    }
}
