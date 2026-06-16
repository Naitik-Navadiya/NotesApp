package org.example.notesapp.controllers;

import org.example.notesapp.exceptions.NoteValidationException;
import org.example.notesapp.exceptions.NotesNotFoundException;
import org.example.notesapp.notes.Note;
import org.example.notesapp.services.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class NotesController {
    private final NoteService noteService;

    public NotesController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/notes")
    public ResponseEntity<?> showAllNotes(){
        return ResponseEntity
                .ok()
                .body(noteService.showAllNotes());
    }
    @GetMapping("/notes/{id}")
    public ResponseEntity<?> getNotesById(@PathVariable long id){
        try{
            Note note = noteService.findNoteById(id);
            return ResponseEntity
                    .ok()
                    .body(note);
        } catch (NotesNotFoundException notesNotFoundException){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Note Not Found");
        }
    }
    @PostMapping("/createNote")
    public ResponseEntity<?> createNote(@RequestBody Note note){
        try {
            noteService.createNote(note);
            return ResponseEntity
                    .ok()
                    .body(note);
        }catch (NoteValidationException noteValidationException){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Title and Description cannot be blank");
        }
        catch (Exception e){
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
    @DeleteMapping("/deleteNote/{id}")
    public ResponseEntity<?> deleteNoteById(@PathVariable long id){
        try{
            noteService.deleteNoteById(id);
            return ResponseEntity
                    .ok()
                    .body("Note Deleted");
        } catch (NotesNotFoundException notesNotFoundException){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Notes Not Found");
        }
    }
    @PutMapping("/updateNote/{id}")
    public ResponseEntity<?> updateNoteById(
            @PathVariable long id, @RequestBody Note note
    ){
        try{
            noteService.updateNote(id, note);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(note);
        } catch (NotesNotFoundException notesNotFoundException){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Note not found");
        } catch (NoteValidationException noteValidationException){
            return ResponseEntity
                    .badRequest()
                    .body("Empty input not allowed");
        }
        catch (Exception e){
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}