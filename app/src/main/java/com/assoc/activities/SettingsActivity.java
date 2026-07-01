package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class SettingsActivity extends AppCompatActivity {

    private LinearLayout profileLayout;
    private LinearLayout dashboardLayout;
    private LinearLayout themeLayout;
    private LinearLayout notificationLayout;
    private LinearLayout associationLayout;
    private LinearLayout meetingLayout;
    private LinearLayout paymentLayout;
    private LinearLayout helpLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        profileLayout = findViewById(R.id.profileLayout);
        dashboardLayout = findViewById(R.id.dashboardLayout);
        themeLayout = findViewById(R.id.themeLayout);
        notificationLayout = findViewById(R.id.notificationLayout);
        associationLayout = findViewById(R.id.associationLayout);
        meetingLayout = findViewById(R.id.meetingLayout);
        paymentLayout = findViewById(R.id.paymentLayout);
        helpLayout = findViewById(R.id.helpLayout);

        profileLayout.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        dashboardLayout.setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDashboardActivity.class)));

        themeLayout.setOnClickListener(v ->
                startActivity(new Intent(this, ThemeActivity.class)));

        notificationLayout.setOnClickListener(v ->
                startActivity(new Intent(this, NotificationActivity.class)));

        associationLayout.setOnClickListener(v ->
                startActivity(new Intent(this, AssociationSettingsActivity.class)));

        meetingLayout.setOnClickListener(v ->
                startActivity(new Intent(this, MeetingSettingsActivity.class)));

        paymentLayout.setOnClickListener(v ->
                startActivity(new Intent(this, PaymentSettingsActivity.class)));

        helpLayout.setOnClickListener(v ->
                startActivity(new Intent(this, HelpActivity.class)));
    }
}