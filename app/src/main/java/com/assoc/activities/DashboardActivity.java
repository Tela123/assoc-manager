package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        findViewById(R.id.btnMembers).setOnClickListener(v ->
                startActivity(new Intent(this, MemberActivity.class)));

        findViewById(R.id.btnMeetings).setOnClickListener(v ->
                startActivity(new Intent(this, MeetingActivity.class)));

        findViewById(R.id.btnContributions).setOnClickListener(v ->
                startActivity(new Intent(this, ContributionActivity.class)));

        findViewById(R.id.btnAttendance).setOnClickListener(v ->
                startActivity(new Intent(this, AttendanceActivity.class)));

        findViewById(R.id.btnEmprunts).setOnClickListener(v ->
                startActivity(new Intent(this, EmpruntActivity.class)));

        findViewById(R.id.btnInvestissements).setOnClickListener(v ->
                startActivity(new Intent(this, InvestissementActivity.class)));

        findViewById(R.id.btnDocuments).setOnClickListener(v ->
                startActivity(new Intent(this, DocumentActivity.class)));

        findViewById(R.id.btnReports).setOnClickListener(v ->
                startActivity(new Intent(this, ReportActivity.class)));

        findViewById(R.id.btnCaisse).setOnClickListener(v ->
                startActivity(new Intent(this, CaisseActivity.class)));
    }
}