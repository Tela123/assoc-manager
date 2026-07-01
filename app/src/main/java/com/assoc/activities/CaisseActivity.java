package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Caisse;

public class CaisseActivity extends AppCompatActivity {

    private TextView tvSolde;
    private TextView tvLastUpdate;

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_caisse);

        db = new DatabaseHelper(this);

        db.initCaisse();

        tvSolde = findViewById(R.id.tvSolde);
        tvLastUpdate = findViewById(R.id.tvLastUpdate);

        loadCaisse();
    }

    private void loadCaisse() {

        Caisse caisse = db.getCaisse();

        if (caisse != null) {

            tvSolde.setText(
                    "Solde: " + caisse.getSolde() + " FCFA"
            );

            tvLastUpdate.setText(
                    "Dernière mise à jour: " + caisse.getLastUpdate()
            );
        }
    }
}