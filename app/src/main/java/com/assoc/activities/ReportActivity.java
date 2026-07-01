package com.assoc.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.ReportAdapter;
import com.assoc.models.Report;

import java.util.ArrayList;

public class ReportActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Report> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        recyclerView = findViewById(R.id.recyclerReports);

        list = new ArrayList<>();

        list.add(new Report(1, 1,
                "Réunion bien déroulée",
                "Décisions importantes prises",
                "01/07/2026"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ReportAdapter(this, list));
    }
}