package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;

public class AttendanceActivity extends AppCompatActivity {

    private RecyclerView recyclerAttendance;
    private Button btnAddAttendance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        recyclerAttendance = findViewById(R.id.recyclerAttendance);
        btnAddAttendance = findViewById(R.id.btnAddAttendance);

        recyclerAttendance.setLayoutManager(
                new LinearLayoutManager(this));

        btnAddAttendance.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AttendanceActivity.this,
                    AddAttendanceActivity.class);

            startActivity(intent);
        });

        loadAttendances();
    }

    private void loadAttendances() {

        // Charger les présences depuis SQLite
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAttendances();
    }
}