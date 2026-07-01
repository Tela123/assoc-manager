package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class EditAttendanceActivity extends AppCompatActivity {

    private Spinner spMember;
    private Spinner spMeeting;
    private Spinner spStatus;
    private Button btnUpdate;

    private int attendanceId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_attendance);

        spMember = findViewById(R.id.spMember);
        spMeeting = findViewById(R.id.spMeeting);
        spStatus = findViewById(R.id.spStatus);
        btnUpdate = findViewById(R.id.btnUpdate);

        attendanceId = getIntent()
                .getIntExtra("id",0);

        btnUpdate.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Présence modifiée",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}