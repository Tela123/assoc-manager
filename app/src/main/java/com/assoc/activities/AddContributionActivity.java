package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class AddContributionActivity extends AppCompatActivity {

    private Spinner spMember;
    private Spinner spStatus;

    private EditText etMontant;
    private EditText etDate;
    private EditText etPeriode;

    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contribution);

        spMember = findViewById(R.id.spMember);
        spStatus = findViewById(R.id.spStatus);

        etMontant = findViewById(R.id.etMontant);
        etDate = findViewById(R.id.etDatePaiement);
        etPeriode = findViewById(R.id.etPeriode);

        btnSave = findViewById(R.id.btnSave);
    }
}