package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.RemboursementAdapter;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Remboursement;

import java.util.ArrayList;

public class RemboursementActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAdd;

    DatabaseHelper db;
    ArrayList<Remboursement> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remboursement);

        recyclerView = findViewById(R.id.recyclerRemboursements);
        btnAdd = findViewById(R.id.btnAddRemboursement);

        db = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddRemboursementActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        list = db.getAllRemboursements();

        RemboursementAdapter adapter =
                new RemboursementAdapter(this, list);

        recyclerView.setAdapter(adapter);
    }
}