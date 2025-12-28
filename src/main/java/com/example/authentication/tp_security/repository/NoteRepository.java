package com.example.authentication.tp_security.repository;

import com.example.authentication.tp_security.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note,Integer> {
    public List<Note> getNotesByUsername(String nom);
}