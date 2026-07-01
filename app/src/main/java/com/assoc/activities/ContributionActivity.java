package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;

public class ContributionActivity extends AppCompatActivity {

    private RecyclerView recyclerContributions;
    private Button btnAddContribution;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contribution);

        recyclerContributions = findViewById(R.id.recyclerContributions);
        btnAddContribution = findViewById(R.id.btnAddContribution);

        recyclerContributions.setLayoutManager(
                new LinearLayoutManager(this));

        btnAddContribution.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ContributionActivity.this,
                    AddContributionActivity.class);

            startActivity(intent);
        });

        loadContributions();
    }

    private void loadContributions() {

        // Charger depuis SQLite
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContributions();
    }
}