package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class AddAttendanceActivity extends AppCompatActivity {

    private Spinner spMember;
    private Spinner spMeeting;
    private Spinner spStatus;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_attendance);

        spMember = findViewById(R.id.spMember);
        spMeeting = findViewById(R.id.spMeeting);
        spStatus = findViewById(R.id.spStatus);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Présence enregistrée",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}