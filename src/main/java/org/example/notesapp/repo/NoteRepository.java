package org.example.notesapp.repo;

import org.example.notesapp.notes.Note;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;


public interface NoteRepository
    extends CrudRepository<Note, Long> {
}
