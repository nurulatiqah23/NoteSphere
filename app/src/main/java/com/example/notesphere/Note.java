package com.example.notesphere;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Note {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String content;
    public String priority;
    public String category;
    public boolean important;
}
