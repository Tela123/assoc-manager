package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Member;

public class EditMemberActivity extends AppCompatActivity {

    private EditText etNom, etPrenom,
            etTelephone, etEmail,
            etFonction;

    private Button btnUpdate;

    private DatabaseHelper db;

    private int memberId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_member);

        db = new DatabaseHelper(this);

        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etTelephone = findViewById(R.id.etTelephone);
        etEmail = findViewById(R.id.etEmail);
        etFonction = findViewById(R.id.etFonction);

        btnUpdate = findViewById(R.id.btnUpdate);

        memberId =
                getIntent().getIntExtra(
                        "member_id",
                        -1
                );

        Member member =
                db.getMemberById(memberId);

        if(member != null){

            etNom.setText(member.getNom());
            etPrenom.setText(member.getPrenom());
            etTelephone.setText(member.getTelephone());
            etEmail.setText(member.getEmail());
            etFonction.setText(member.getFonction());
        }

        btnUpdate.setOnClickListener(v -> {

            Member m = new Member();

            m.setId(memberId);
            m.setNom(etNom.getText().toString());
            m.setPrenom(etPrenom.getText().toString());
            m.setTelephone(etTelephone.getText().toString());
            m.setEmail(etEmail.getText().toString());
            m.setFonction(etFonction.getText().toString());

            db.updateMember(m);

            Toast.makeText(
                    this,
                    "Membre modifié",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}