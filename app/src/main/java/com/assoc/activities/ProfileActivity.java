package com.assoc.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;

public class ProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        SharedPreferences prefs =
                getSharedPreferences("USER_PREFS", MODE_PRIVATE);

        etName.setText(prefs.getString("name", ""));
        etEmail.setText(prefs.getString("email", ""));
        etPhone.setText(prefs.getString("phone", ""));

        btnSave.setOnClickListener(v -> {

            prefs.edit()
                    .putString("name", etName.getText().toString())
                    .putString("email", etEmail.getText().toString())
                    .putString("phone", etPhone.getText().toString())
                    .apply();

            Toast.makeText(this,
                    "Profil enregistré",
                    Toast.LENGTH_SHORT).show();
        });
    }
}