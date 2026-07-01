package com.assoc.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Member;

public class ViewMemberActivity extends AppCompatActivity {

    private TextView tvNom;
    private TextView tvPrenom;
    private TextView tvTelephone;
    private TextView tvEmail;
    private TextView tvFonction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_member);

        tvNom = findViewById(R.id.tvNom);
        tvPrenom = findViewById(R.id.tvPrenom);
        tvTelephone = findViewById(R.id.tvTelephone);
        tvEmail = findViewById(R.id.tvEmail);
        tvFonction = findViewById(R.id.tvFonction);

        int memberId =
                getIntent().getIntExtra(
                        "member_id",
                        -1
                );

        DatabaseHelper db =
                new DatabaseHelper(this);

        Member member =
                db.getMemberById(memberId);

        if(member != null){

            tvNom.setText(member.getNom());
            tvPrenom.setText(member.getPrenom());
            tvTelephone.setText(member.getTelephone());
            tvEmail.setText(member.getEmail());
            tvFonction.setText(member.getFonction());
        }
    }
}