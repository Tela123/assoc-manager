package com.assoc.adapters;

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
import com.assoc.activities.EditContributionActivity;
import com.assoc.activities.ViewContributionActivity;
import com.assoc.models.Contribution;

import java.util.ArrayList;

public class ContributionAdapter
        extends RecyclerView.Adapter<ContributionAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Contribution> contributions;

    public ContributionAdapter(Context context,
                               ArrayList<Contribution> contributions) {
        this.context = context;
        this.contributions = contributions;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvMemberId;
        TextView tvMontant;
        TextView tvPeriode;
        TextView tvStatut;

        ImageButton btnView;
        ImageButton btnEdit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvMemberId = itemView.findViewById(R.id.tvMemberId);
            tvMontant = itemView.findViewById(R.id.tvMontant);
            tvPeriode = itemView.findViewById(R.id.tvPeriode);
            tvStatut = itemView.findViewById(R.id.tvStatut);

            btnView = itemView.findViewById(R.id.btnView);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_contribution,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Contribution contribution = contributions.get(position);

        holder.tvMemberId.setText(
                "Membre : " + contribution.getMemberId());

        holder.tvMontant.setText(
                contribution.getMontant() + " FCFA");

        holder.tvPeriode.setText(
                contribution.getPeriode());

        holder.tvStatut.setText(
                contribution.getStatut());

        holder.btnView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    ViewContributionActivity.class);

            intent.putExtra(
                    "montant",
                    String.valueOf(contribution.getMontant()));

            intent.putExtra(
                    "date",
                    contribution.getDatePaiement());

            intent.putExtra(
                    "periode",
                    contribution.getPeriode());

            intent.putExtra(
                    "statut",
                    contribution.getStatut());

            context.startActivity(intent);
        });

        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    EditContributionActivity.class);

            intent.putExtra(
                    "id",
                    contribution.getId());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return contributions.size();
    }
}