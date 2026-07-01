package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class AssociationSettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_association_settings);

        Button btnSave = findViewById(R.id.btnSaveAssociation);

        btnSave.setOnClickListener(v ->
                Toast.makeText(this,
                        "Informations enregistrées",
                        Toast.LENGTH_SHORT).show());
    }
}