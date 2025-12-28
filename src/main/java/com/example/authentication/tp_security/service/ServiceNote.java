package com.example.authentication.tp_security.service;

import com.example.authentication.tp_security.model.Note;
import com.example.authentication.tp_security.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceNote {
    @Autowired
    NoteRepository noteRepository;
    public List<Note> listeNote(){
        return noteRepository.findAll();
    }
    public List<Note> listeNoteParUser(String nom){
        return noteRepository.getNotesByUsername(nom);
    }
}
