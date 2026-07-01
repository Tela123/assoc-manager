package com.assoc.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.adapters.MemberAdapter;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Member;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MemberActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;

    private MemberAdapter adapter;
    private ArrayList<Member> memberList;

    private DatabaseHelper db;

    @Override
    protected void onResume() {
        super.onResume();

        memberList.clear();
        memberList.addAll(db.getAllMembers());
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member);

        db = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerMembers);
        fabAdd = findViewById(R.id.fabAddMember);

        memberList = new ArrayList<>();

        adapter = new MemberAdapter(
                this,
                memberList
        );

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MemberActivity.this,
                                AddMemberActivity.class
                        )
                ));
    }
}