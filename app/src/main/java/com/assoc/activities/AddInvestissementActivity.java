package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Investissement;

public class AddInvestissementActivity extends AppCompatActivity {

    private EditText etProjet;
    private EditText etMontant;
    private EditText etRendement;
    private EditText etDate;

    private Button btnSave;

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_investissement);

        db = new DatabaseHelper(this);

        etProjet = findViewById(R.id.etProjet);
        etMontant = findViewById(R.id.etMontant);
        etRendement = findViewById(R.id.etRendement);
        etDate = findViewById(R.id.etDate);

        btnSave = findViewById(R.id.btnSaveInvestissement);

        btnSave.setOnClickListener(v -> saveInvestissement());
    }

    private void saveInvestissement() {

        Investissement investissement =
                new Investissement();

        investissement.setProjet(
                etProjet.getText().toString()
        );

        investissement.setMontant(
                Double.parseDouble(
                        etMontant.getText().toString()
                )
        );

        investissement.setRendement(
                Double.parseDouble(
                        etRendement.getText().toString()
                )
        );

        investissement.setDate(
                etDate.getText().toString()
        );

        long result =
                db.insertInvestissement(
                        investissement
                );

        if(result > 0){

            Toast.makeText(
                    this,
                    "Investissement ajouté",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        }else{

            Toast.makeText(
                    this,
                    "Erreur",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}