package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Emprunt;

import com.assoc.adapters.EmpruntAdapter;

import java.util.ArrayList;

public class EmpruntActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAddEmprunt;

    DatabaseHelper db;
    ArrayList<Emprunt> emprunts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emprunt);

        db = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerEmprunts);
        btnAddEmprunt = findViewById(R.id.btnAddEmprunt);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadData();

        btnAddEmprunt.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                EmpruntActivity.this,
                                AddEmpruntActivity.class
                        )
                )
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        emprunts = db.getAllEmprunts();

        EmpruntAdapter adapter =
                new EmpruntAdapter(
                        this,
                        emprunts
                );

        recyclerView.setAdapter(adapter);
    }
}