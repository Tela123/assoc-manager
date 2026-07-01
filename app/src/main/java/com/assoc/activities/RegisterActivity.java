package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;

    private Button btnCreateAccount;

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnCreateAccount =
                findViewById(R.id.btnCreateAccount);

        btnCreateAccount.setOnClickListener(
                v -> registerUser()
        );
    }

    private void registerUser() {

        String name =
                etName.getText().toString().trim();

        String email =
                etEmail.getText().toString().trim();

        String password =
                etPassword.getText().toString().trim();

        if (name.isEmpty()
                || email.isEmpty()
                || password.isEmpty()) {

            Toast.makeText(
                    this,
                    "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        long result =
                db.insertUser(
                        name,
                        email,
                        password
                );

        if (result > 0) {

            Toast.makeText(
                    this,
                    "Compte créé avec succès",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Utilisateur déjà existant",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}