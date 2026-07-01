package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class ViewAttendanceActivity extends AppCompatActivity {

    private TextView tvId;
    private TextView tvMemberId;
    private TextView tvMeetingId;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_attendance);

        tvId = findViewById(R.id.tvId);
        tvMemberId = findViewById(R.id.tvMemberId);
        tvMeetingId = findViewById(R.id.tvMeetingId);
        tvStatus = findViewById(R.id.tvStatus);

        tvId.setText(
                String.valueOf(
                        getIntent().getIntExtra("id",0)));

        tvMemberId.setText(
                String.valueOf(
                        getIntent().getIntExtra("memberId",0)));

        tvMeetingId.setText(
                String.valueOf(
                        getIntent().getIntExtra("meetingId",0)));

        tvStatus.setText(
                getIntent().getStringExtra("status"));
    }
}