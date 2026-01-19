package com.example.notesphere;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class CategoriesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_categories);

        // Category clicks
        findViewById(R.id.tvWork).setOnClickListener(v -> open("Work"));
        findViewById(R.id.tvStudy).setOnClickListener(v -> open("Study"));
        findViewById(R.id.tvPersonal).setOnClickListener(v -> open("Personal"));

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

    private void open(String category) {
        Intent i = new Intent(this, CategoryNotesActivity.class);
        i.putExtra("category", category);
        startActivity(i);
    }
}
