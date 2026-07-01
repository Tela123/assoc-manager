package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Emprunt;

public class AddEmpruntActivity extends AppCompatActivity {

    EditText etMemberId;
    EditText etMontant;
    EditText etInteret;
    EditText etDateEmprunt;
    EditText etDateEcheance;

    Button btnSave;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_emprunt);

        db = new DatabaseHelper(this);

        etMemberId = findViewById(R.id.etMemberId);
        etMontant = findViewById(R.id.etMontant);
        etInteret = findViewById(R.id.etInteret);
        etDateEmprunt = findViewById(R.id.etDateEmprunt);
        etDateEcheance = findViewById(R.id.etDateEcheance);

        btnSave = findViewById(R.id.btnSaveEmprunt);

        btnSave.setOnClickListener(v -> saveEmprunt());
    }

    private void saveEmprunt() {

        double montant =
                Double.parseDouble(etMontant.getText().toString());

        double interet =
                Double.parseDouble(etInteret.getText().toString());

        double total =
                montant + (montant * interet / 100);

        Emprunt e = new Emprunt();

        e.setMemberId(
                Integer.parseInt(
                        etMemberId.getText().toString()
                )
        );

        e.setMontant(montant);
        e.setInteret(interet);
        e.setMontantTotal(total);
        e.setDateEmprunt(etDateEmprunt.getText().toString());
        e.setDateEcheance(etDateEcheance.getText().toString());
        e.setStatut("EN_COURS");

        long result = db.insertEmprunt(e);

        if(result > 0){

            Toast.makeText(
                    this,
                    "Emprunt enregistré",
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