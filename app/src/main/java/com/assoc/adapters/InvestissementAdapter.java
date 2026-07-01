package com.assoc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.models.Investissement;

import java.util.ArrayList;

public class InvestissementAdapter
        extends RecyclerView.Adapter<InvestissementAdapter.ViewHolder> {

    Context context;
    ArrayList<Investissement> list;

    public InvestissementAdapter(
            Context context,
            ArrayList<Investissement> list) {

        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater
                .from(context)
                .inflate(
                        R.layout.item_investissement,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Investissement i = list.get(position);

        holder.tvProjet.setText(i.getProjet());

        holder.tvMontant.setText(
                "Montant : " + i.getMontant()
        );

        holder.tvRendement.setText(
                "Rendement : " + i.getRendement() + "%"
        );

        holder.tvBenefice.setText(
                "Bénéfice : " + i.getBenefice()
        );

        holder.tvTotal.setText(
                "Valeur finale : " +
                        i.getMontantFinal()
        );

        holder.tvDate.setText(
                "Date : " + i.getDate()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvProjet;
        TextView tvMontant;
        TextView tvRendement;
        TextView tvBenefice;
        TextView tvTotal;
        TextView tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvProjet = itemView.findViewById(R.id.tvProjet);
            tvMontant = itemView.findViewById(R.id.tvMontant);
            tvRendement = itemView.findViewById(R.id.tvRendement);
            tvBenefice = itemView.findViewById(R.id.tvBenefice);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}