package com.assoc.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.activities.EditMemberActivity;
import com.assoc.activities.ViewMemberActivity;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Member;

import java.util.ArrayList;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.MemberViewHolder> {

    private Context context;
    private ArrayList<Member> memberList;
    private DatabaseHelper db;

    public MemberAdapter(Context context, ArrayList<Member> memberList) {
        this.context = context;
        this.memberList = memberList;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_member, parent, false);

        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {

        Member member = memberList.get(position);

        holder.tvNom.setText(
                member.getNom() + " " + member.getPrenom()
        );

        holder.tvFonction.setText(
                member.getFonction()
        );

        holder.tvTelephone.setText(
                member.getTelephone()
        );

        // AFFICHER
        holder.btnView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    ViewMemberActivity.class
            );

            intent.putExtra(
                    "member_id",
                    member.getId()
            );

            context.startActivity(intent);
        });

        // MODIFIER
        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    EditMemberActivity.class
            );

            intent.putExtra(
                    "member_id",
                    member.getId()
            );

            context.startActivity(intent);
        });

        // SUPPRIMER
        holder.btnDelete.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(context);

            builder.setTitle("Suppression");
            builder.setMessage(
                    "Voulez-vous supprimer ce membre ?"
            );

            builder.setPositiveButton("Oui", (dialog, which) -> {

                db.deleteMember(member.getId());

                memberList.remove(position);

                notifyItemRemoved(position);
                notifyItemRangeChanged(
                        position,
                        memberList.size()
                );
            });

            builder.setNegativeButton(
                    "Non",
                    null
            );

            builder.show();
        });
    }

    @Override
    public int getItemCount() {
        return memberList.size();
    }

    public static class MemberViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNom;
        TextView tvFonction;
        TextView tvTelephone;

        ImageButton btnView;
        ImageButton btnEdit;
        ImageButton btnDelete;

        public MemberViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNom = itemView.findViewById(R.id.tvNom);
            tvFonction = itemView.findViewById(R.id.tvFonction);
            tvTelephone = itemView.findViewById(R.id.tvTelephone);

            btnView = itemView.findViewById(R.id.btnView);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}