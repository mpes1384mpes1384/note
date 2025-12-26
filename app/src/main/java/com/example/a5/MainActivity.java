package com.example.a5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    NoteDatabase db;
    NoteAdapter adapter;
    RecyclerView recyclerView;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = NoteDatabase.getInstance(this);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadNotes();

        btnAdd.setOnClickListener(v -> showAddDialog());
    }

    private void loadNotes() {
        List<Note> notes = db.noteDao().getAllNotes();
        adapter = new NoteAdapter(notes);
        recyclerView.setAdapter(adapter);
    }

    private void showAddDialog() {
        View view = getLayoutInflater().inflate(R.layout.dialog_add_note, null);

        EditText edtTitle = view.findViewById(R.id.edtTitle);
        EditText edtContent = view.findViewById(R.id.edtContent);

        new AlertDialog.Builder(this)
                .setTitle("نوت جدید")
                .setView(view)
                .setPositiveButton("ذخیره", (dialog, which) -> {
                    db.noteDao().insert(
                            new Note(edtTitle.getText().toString(), edtContent.getText().toString())
                    );
                    loadNotes();
                })
                .setNegativeButton("لغو", null)
                .show();
    }
}
