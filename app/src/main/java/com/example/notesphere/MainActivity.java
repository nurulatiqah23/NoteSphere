package com.example.notesphere;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private NoteAdapter adapter;
    private NoteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Database
        db = NoteDatabase.getInstance(this);

        // 🔹 RecyclerView
        RecyclerView rv = findViewById(R.id.rvNotes);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new NoteAdapter(
                new ArrayList<>(db.noteDao().getAllNotes())
        );
        rv.setAdapter(adapter);

        // ➕ Add Note
        findViewById(R.id.fabAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class))
        );

        // 🔍 SEARCH FUNCTION (REAL SQLITE SEARCH)
        EditText search = findViewById(R.id.etSearch);
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                String keyword = s.toString().trim();

                List<Note> results;
                if (keyword.isEmpty()) {
                    results = db.noteDao().getAllNotes();
                } else {
                    results = db.noteDao().searchNotes(keyword);
                }

                adapter.setNotes(results);
            }
        });

        // ⬇️ Bottom Navigation
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        nav.setSelectedItemId(R.id.nav_home);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_categories) {
                startActivity(new Intent(this, CategoriesActivity.class));
                return true;
            } else if (id == R.id.nav_important) {
                startActivity(new Intent(this, ImportantActivity.class));
                return true;
            }
            return false;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.setNotes(db.noteDao().getAllNotes());
    }
}
