package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Meeting;

public class AddMeetingActivity extends AppCompatActivity {

    EditText etTitle, etDate, etLocation;
    Button btnSave;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meeting);

        db = new DatabaseHelper(this);

        etTitle = findViewById(R.id.etTitle);
        etDate = findViewById(R.id.etDate);
        etLocation = findViewById(R.id.etLocation);

        btnSave = findViewById(R.id.btnSaveMeeting);

        btnSave.setOnClickListener(v -> {

            Meeting meeting = new Meeting();

            meeting.setTitre(
                    etTitle.getText().toString()
            );

            meeting.setDate(
                    etDate.getText().toString()
            );

            meeting.setLieu(
                    etLocation.getText().toString()
            );

            db.insertMeeting(meeting);

            finish();
        });
    }
}