package com.assoc.activities;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class NotificationActivity extends AppCompatActivity {

    private Switch swSound;
    private Switch swMeeting;
    private Switch swPayment;
    private Switch swDocument;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        swSound = findViewById(R.id.swSound);
        swMeeting = findViewById(R.id.swMeeting);
        swPayment = findViewById(R.id.swPayment);
        swDocument = findViewById(R.id.swDocument);

        swSound.setOnCheckedChangeListener((b,v)->
                Toast.makeText(this,"Son modifié",Toast.LENGTH_SHORT).show());
    }
}