package com.example.notesphere;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(Note note);

    @Delete
    void delete(Note note);

    @Query("SELECT * FROM Note ORDER BY id DESC")
    List<Note> getAllNotes();

    @Query("SELECT * FROM Note WHERE important = 1")
    List<Note> getImportantNotes();

    @Query("SELECT * FROM Note WHERE category = :category")
    List<Note> getNotesByCategory(String category);

    // 🔍 SEARCH FUNCTION
    @Query("SELECT * FROM Note WHERE title LIKE '%' || :keyword || '%' OR content LIKE '%' || :keyword || '%'")
    List<Note> searchNotes(String keyword);

    @Query("SELECT * FROM Note WHERE id = :id LIMIT 1")
    Note getNoteById(int id);

}
