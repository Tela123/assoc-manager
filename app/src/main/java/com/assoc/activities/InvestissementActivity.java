package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.InvestissementAdapter;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Investissement;

import java.util.ArrayList;

public class InvestissementActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Button btnAddInvestissement;

    private DatabaseHelper db;
    private ArrayList<Investissement> investissements;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_investissement);

        db = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerInvestissements);
        btnAddInvestissement = findViewById(R.id.btnAddInvestissement);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddInvestissement.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                this,
                                AddInvestissementActivity.class
                        )
                )
        );

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        investissements = db.getAllInvestissements();

        InvestissementAdapter adapter =
                new InvestissementAdapter(
                        this,
                        investissements
                );

        recyclerView.setAdapter(adapter);
    }
}