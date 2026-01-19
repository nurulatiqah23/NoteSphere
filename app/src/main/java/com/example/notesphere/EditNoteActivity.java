package com.example.notesphere;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class EditNoteActivity extends AppCompatActivity {

    private Note note;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_edit_note);

        int noteId = getIntent().getIntExtra("note_id", -1);

        // 🔹 Load note from Room
        NoteDatabase db = NoteDatabase.getInstance(this);
        note = db.noteDao().getNoteById(noteId);

        EditText title = findViewById(R.id.etTitle);
        EditText content = findViewById(R.id.etContent);
        Spinner priority = findViewById(R.id.spPriority);
        Spinner category = findViewById(R.id.spCategory);
        Switch important = findViewById(R.id.swImportant);

        title.setText(note.title);
        content.setText(note.content);
        important.setChecked(note.important);

        ArrayAdapter<String> pAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"High", "Medium", "Low"}
        );
        priority.setAdapter(pAdapter);
        priority.setSelection(pAdapter.getPosition(note.priority));

        ArrayAdapter<String> cAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Work", "Study", "Personal"}
        );
        category.setAdapter(cAdapter);
        category.setSelection(cAdapter.getPosition(note.category));

        // 🔹 UPDATE NOTE
        findViewById(R.id.btnUpdate).setOnClickListener(v -> {
            note.title = title.getText().toString();
            note.content = content.getText().toString();
            note.priority = priority.getSelectedItem().toString();
            note.category = category.getSelectedItem().toString();
            note.important = important.isChecked();

            db.noteDao().insert(note); // or update() if you have it
            finish();
        });
    }
}
