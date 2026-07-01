package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Remboursement;

public class AddRemboursementActivity extends AppCompatActivity {

    private EditText etEmpruntId;
    private EditText etMontant;
    private EditText etDate;
    private Button btnSave;

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_remboursement);

        db = new DatabaseHelper(this);

        etEmpruntId = findViewById(R.id.etEmpruntId);
        etMontant = findViewById(R.id.etMontant);
        etDate = findViewById(R.id.etDate);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> save());
    }

    private void save() {

        if (etEmpruntId.getText().toString().isEmpty()
                || etMontant.getText().toString().isEmpty()
                || etDate.getText().toString().isEmpty()) {

            Toast.makeText(this, "Remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        Remboursement r = new Remboursement();

        r.setEmpruntId(Integer.parseInt(etEmpruntId.getText().toString()));
        r.setMontant(Double.parseDouble(etMontant.getText().toString()));
        r.setDate(etDate.getText().toString());

        long result = db.insertRemboursement(r);

        if (result > 0) {
            Toast.makeText(this, "Remboursement ajouté", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erreur insertion", Toast.LENGTH_SHORT).show();
        }
    }
}