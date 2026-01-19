package com.example.notesphere;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;


import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_note);

        EditText title = findViewById(R.id.etTitle);
        EditText content = findViewById(R.id.etContent);
        Spinner priority = findViewById(R.id.spPriority);
        Spinner category = findViewById(R.id.spCategory);
        SwitchCompat important = findViewById(R.id.swImportant);


        priority.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"High", "Medium", "Low"}
        ));

        category.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Work", "Study", "Personal"}
        ));

        findViewById(R.id.btnSave).setOnClickListener(v -> {

            Note note = new Note();
            note.title = title.getText().toString();
            note.content = content.getText().toString();
            note.priority = priority.getSelectedItem().toString();
            note.category = category.getSelectedItem().toString();
            note.important = important.isChecked();

            NoteDatabase.getInstance(this)
                    .noteDao()
                    .insert(note);

            finish();
        });

    }
}
