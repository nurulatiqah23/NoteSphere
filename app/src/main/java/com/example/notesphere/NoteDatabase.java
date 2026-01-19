package com.example.notesphere;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Note.class}, version = 1)
public abstract class NoteDatabase extends RoomDatabase {

    private static NoteDatabase instance;

    public abstract NoteDao noteDao();

    public static synchronized NoteDatabase getInstance(Context ctx) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    NoteDatabase.class,
                    "notes_db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
