package com.assoc.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;

public class DeleteMemberActivity extends AppCompatActivity {

    private Button btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_member);

        btnDelete = findViewById(R.id.btnDelete);

        int memberId =
                getIntent().getIntExtra(
                        "member_id",
                        -1
                );

        DatabaseHelper db =
                new DatabaseHelper(this);

        btnDelete.setOnClickListener(v -> {

            db.deleteMember(memberId);

            Toast.makeText(
                    this,
                    "Membre supprimé",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}