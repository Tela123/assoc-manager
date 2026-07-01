package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class ViewContributionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_contribution);

        TextView tvMember = findViewById(R.id.tvMember);
        TextView tvMontant = findViewById(R.id.tvMontant);
        TextView tvDate = findViewById(R.id.tvDate);
        TextView tvPeriode = findViewById(R.id.tvPeriode);
        TextView tvStatut = findViewById(R.id.tvStatut);

        tvMember.setText(getIntent().getStringExtra("member"));
        tvMontant.setText(getIntent().getStringExtra("montant"));
        tvDate.setText(getIntent().getStringExtra("date"));
        tvPeriode.setText(getIntent().getStringExtra("periode"));
        tvStatut.setText(getIntent().getStringExtra("statut"));
    }
}