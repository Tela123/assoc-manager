package com.assoc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.models.Emprunt;

import java.util.ArrayList;

public class EmpruntAdapter extends RecyclerView.Adapter<EmpruntAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Emprunt> emprunts;

    public EmpruntAdapter(Context context, ArrayList<Emprunt> emprunts) {
        this.context = context;
        this.emprunts = emprunts;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_emprunt, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Emprunt e = emprunts.get(position);

        holder.tvMember.setText("Membre ID : " + e.getMemberId());

        holder.tvMontant.setText(
                "Montant : " + e.getMontant()
        );

        holder.tvInteret.setText(
                "Intérêt : " + e.getInteret() + "%"
        );

        holder.tvTotal.setText(
                "Total : " + e.getMontantTotal()
        );

        holder.tvDate.setText(
                "Échéance : " + e.getDateEcheance()
        );

        holder.tvStatut.setText(
                "Statut : " + e.getStatut()
        );
    }

    @Override
    public int getItemCount() {
        return emprunts.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvMember;
        TextView tvMontant;
        TextView tvInteret;
        TextView tvTotal;
        TextView tvDate;
        TextView tvStatut;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvMember = itemView.findViewById(R.id.tvMember);
            tvMontant = itemView.findViewById(R.id.tvMontant);
            tvInteret = itemView.findViewById(R.id.tvInteret);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvStatut = itemView.findViewById(R.id.tvStatut);
        }
    }
}