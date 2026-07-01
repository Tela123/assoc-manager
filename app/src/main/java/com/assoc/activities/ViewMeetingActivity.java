package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Meeting;

public class ViewMeetingActivity extends AppCompatActivity {

    TextView tvTitle;
    TextView tvDate;
    TextView tvLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_meeting);

        tvTitle = findViewById(R.id.tvTitle);
        tvDate = findViewById(R.id.tvDate);
        tvLocation = findViewById(R.id.tvLocation);

        int meetingId =
                getIntent().getIntExtra(
                        "meeting_id",
                        -1
                );

        DatabaseHelper db =
                new DatabaseHelper(this);

        Meeting meeting =
                db.getMeetingById(meetingId);

        if (meeting != null) {

            tvTitle.setText(
                    meeting.getTitre()
            );

            tvDate.setText(
                    meeting.getDate()
            );

            tvLocation.setText(
                    meeting.getLieu()
            );
        }
    }
}