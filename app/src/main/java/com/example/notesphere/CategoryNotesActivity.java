package com.example.notesphere;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CategoryNotesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_category_notes);

        // Get category name
        String category = getIntent().getStringExtra("category");

        // ✅ RecyclerView MUST be declared
        RecyclerView rv = findViewById(R.id.rvCategoryNotes);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // ✅ Load notes from DATABASE only
        List<Note> notes = NoteDatabase
                .getInstance(this)
                .noteDao()
                .getNotesByCategory(category);

        rv.setAdapter(new NoteAdapter(new ArrayList<>(notes)));

        // Bottom navigation
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        nav.setSelectedItemId(R.id.nav_categories);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (id == R.id.nav_categories) {
                return true;
            } else if (id == R.id.nav_important) {
                startActivity(new Intent(this, ImportantActivity.class));
                return true;
            }
            return false;
        });
    }
}
