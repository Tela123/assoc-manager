package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.DocumentAdapter;
import com.assoc.models.Document;

import java.util.ArrayList;

public class DocumentActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAdd;

    ArrayList<Document> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document);

        recyclerView = findViewById(R.id.recyclerDocuments);
        btnAdd = findViewById(R.id.btnAddDocument);

        list = new ArrayList<>();

        list.add(new Document(1, 1, "PV Réunion", "PV",
                "/docs/pv1.pdf", "01/07/2026"));

        list.add(new Document(2, 1, "Convocation", "CONVOCATION",
                "/docs/conv1.pdf", "01/07/2026"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(new DocumentAdapter(this, list));

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddDocumentActivity.class)));
    }
}