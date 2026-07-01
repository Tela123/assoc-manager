package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class PersonalDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_dashboard);

        TextView tvMeetings =
                findViewById(R.id.tvMeetings);

        TextView tvAttendance =
                findViewById(R.id.tvAttendance);

        TextView tvContributions =
                findViewById(R.id.tvContributions);

        tvMeetings.setText("Réunions : 12");
        tvAttendance.setText("Présences : 10");
        tvContributions.setText("Cotisations : 150000 FCFA");
    }
}