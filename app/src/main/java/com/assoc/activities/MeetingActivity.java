package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.MeetingAdapter;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Meeting;

import java.util.ArrayList;

public class MeetingActivity extends AppCompatActivity {

    private RecyclerView recyclerMeetings;
    private Button btnAddMeeting;

    private DatabaseHelper db;
    private ArrayList<Meeting> meetings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meeting);

        db = new DatabaseHelper(this);

        recyclerMeetings = findViewById(R.id.recyclerMeetings);
        btnAddMeeting = findViewById(R.id.btnAddMeeting);

        recyclerMeetings.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddMeeting.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MeetingActivity.this,
                                AddMeetingActivity.class
                        )
                )
        );

        loadMeetings();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMeetings();
    }

    private void loadMeetings() {

        meetings = db.getAllMeetings();

        MeetingAdapter adapter =
                new MeetingAdapter(
                        this,
                        meetings
                );

        recyclerMeetings.setAdapter(adapter);
    }
}