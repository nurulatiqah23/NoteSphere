package com.example.notesphere;

import android.content.Intent;
import android.os.Bundle;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class ImportantActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_important);

        // RecyclerView
        RecyclerView rv = findViewById(R.id.rvImportant);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<Note> importantNotes =
                NoteDatabase.getInstance(this)
                        .noteDao()
                        .getImportantNotes();

        rv.setAdapter(new NoteAdapter(new ArrayList<>(importantNotes)));


        // Bottom navigation
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        nav.setSelectedItemId(R.id.nav_important);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (id == R.id.nav_categories) {
                startActivity(new Intent(this, CategoriesActivity.class));
                return true;
            } else if (id == R.id.nav_important) {
                return true;
            }
            return false;
        });
    }
}
