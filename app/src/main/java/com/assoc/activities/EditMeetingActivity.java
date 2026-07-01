package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Meeting;

public class EditMeetingActivity extends AppCompatActivity {

    EditText etTitle, etDate, etLocation;
    Button btnUpdate;

    DatabaseHelper db;
    int meetingId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_meeting);

        db = new DatabaseHelper(this);

        etTitle = findViewById(R.id.etTitle);
        etDate = findViewById(R.id.etDate);
        etLocation = findViewById(R.id.etLocation);

        btnUpdate = findViewById(R.id.btnUpdate);

        meetingId =
                getIntent().getIntExtra(
                        "meeting_id",
                        -1
                );

        Meeting meeting =
                db.getMeetingById(meetingId);

        if (meeting != null) {

            etTitle.setText(meeting.getTitre());
            etDate.setText(meeting.getDate());
            etLocation.setText(meeting.getLieu());
        }

        btnUpdate.setOnClickListener(v -> {

            meeting.setTitre(
                    etTitle.getText().toString()
            );

            meeting.setDate(
                    etDate.getText().toString()
            );

            meeting.setLieu(
                    etLocation.getText().toString()
            );

            db.updateMeeting(meeting);

            finish();
        });
    }
}