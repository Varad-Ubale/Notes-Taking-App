package com.vktech.keepnotesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    EditText inputNote;
    Button addButton;
    RecyclerView recyclerView;
    NoteAdapter adapter;
    List<Note> noteList;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNote = findViewById(R.id.inputNote);
        addButton = findViewById(R.id.addButton);
        recyclerView = findViewById(R.id.recyclerView);

        dbHelper = new DBHelper(this);
        noteList = dbHelper.getAllNotes();

        adapter = new NoteAdapter(this, noteList, dbHelper);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addButton.setOnClickListener(v -> {
            String note = inputNote.getText().toString().trim();
            if (!note.isEmpty()) {
                dbHelper.insertNote(note);
                noteList.clear();
                noteList.addAll(dbHelper.getAllNotes());
                adapter.notifyDataSetChanged();
                inputNote.setText("");
            }
        });
    }
}