package com.example.notesphere;

import android.content.Intent;
import android.view.*;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.VH> {

    private ArrayList<Note> notes;

    public NoteAdapter(ArrayList<Note> notes) {
        this.notes = notes;
    }

    // 🔹 NEW: update notes (used by search)
    public void setNotes(List<Note> newNotes) {
        notes.clear();
        notes.addAll(newNotes);
        notifyDataSetChanged();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView t, c, p, cat, star;

        VH(View v) {
            super(v);
            t = v.findViewById(R.id.tvTitle);
            c = v.findViewById(R.id.tvContent);
            p = v.findViewById(R.id.tvPriority);
            cat = v.findViewById(R.id.tvCategory);
            star = v.findViewById(R.id.tvImportant);
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int v) {
        return new VH(LayoutInflater.from(p.getContext())
                .inflate(R.layout.item_note, p, false));
    }

    @Override
    public void onBindViewHolder(VH h, int pos) {
        Note n = notes.get(pos);

        h.t.setText(n.title);
        h.c.setText(n.content);
        h.p.setText(n.priority);
        h.cat.setText(n.category);
        h.star.setVisibility(n.important ? View.VISIBLE : View.GONE);

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), EditNoteActivity.class);
            i.putExtra("note_id", n.id);
            v.getContext().startActivity(i);
        });

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), EditNoteActivity.class);
            i.putExtra("note_id", n.id);
            v.getContext().startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}
