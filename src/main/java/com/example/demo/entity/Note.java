package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Random;
import java.util.random.RandomGenerator;

@Getter
@Entity
@NoArgsConstructor
public class Note {
    @Id
    private Long id;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "content", nullable = false)
    private String content;

    public Note(String title, String content) {
        this.content = content;
        this.title = title;
        id = RandomGenerator.getDefault().nextLong();
    }

    public void updateTitle(String newTitle) {
        title = newTitle;
    }
    public void updateContent(String newContent) {
        content = newContent;
    }

    @Override
    public String toString() {
        return "ID: " + id + " Title: " + title + " Content: " + content;
    }
}
