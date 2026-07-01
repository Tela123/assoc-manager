package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Member;

public class AddMemberActivity extends AppCompatActivity {

    private EditText etNom, etPrenom, etTelephone,
            etEmail, etFonction;

    private Button btnSave;

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_member);

        db = new DatabaseHelper(this);

        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etTelephone = findViewById(R.id.etTelephone);
        etEmail = findViewById(R.id.etEmail);
        etFonction = findViewById(R.id.etFonction);

        btnSave = findViewById(R.id.btnSaveMember);

        btnSave.setOnClickListener(v -> saveMember());
    }

    private void saveMember() {

        Member member = new Member();

        member.setNom(etNom.getText().toString());
        member.setPrenom(etPrenom.getText().toString());
        member.setTelephone(etTelephone.getText().toString());
        member.setEmail(etEmail.getText().toString());
        member.setFonction(etFonction.getText().toString());

        long result = db.insertMember(member);

        if(result > 0){

            Toast.makeText(
                    this,
                    "Membre ajouté",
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