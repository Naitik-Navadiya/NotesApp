package org.example.notesapp.services;

import org.example.notesapp.errordetails.ErrorDetails;
import org.example.notesapp.exceptions.NoteValidationException;
import org.example.notesapp.exceptions.NotesNotFoundException;
import org.example.notesapp.notes.Note;
import org.example.notesapp.repo.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository noteRepository;
    private ErrorDetails errorDetails = new ErrorDetails();

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public Iterable<Note> showAllNotes(){
        return noteRepository.findAll();
    }

    public Note findNoteById(long id){
        Optional<Note> note = noteRepository.findById(id);
        if (note.isPresent()){
            return note.get();
        }
        else{
            throw new NotesNotFoundException();
        }
    }

    public void createNote(Note note){
        if(note.getTitle().isBlank() || note.getDescription().isBlank()){
            throw new NoteValidationException();
        }
        noteRepository.save(note);
    }
    public void deleteNoteById(long id){
        Optional<Note> note = noteRepository.findById(id);
        if (note.isPresent()){
            noteRepository.deleteById(id);
        }else {
            throw new NotesNotFoundException();
        }
    }
    public void updateNote(long id, Note note){
        Note currNote = findNoteById(id);
        if(note.getTitle().isBlank() || note.getDescription().isBlank()){
            throw new NoteValidationException();
        }else{
            currNote.setTitle(note.getTitle());
            currNote.setDescription(note.getDescription());
            noteRepository.save(currNote);
        }
    }
}
