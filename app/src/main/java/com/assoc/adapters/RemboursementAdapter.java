package com.assoc.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Remboursement;

import java.util.ArrayList;

public class RemboursementAdapter extends RecyclerView.Adapter<RemboursementAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Remboursement> list;
    private DatabaseHelper db;

    public RemboursementAdapter(Context context, ArrayList<Remboursement> list) {
        this.context = context;
        this.list = list;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_remboursement, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Remboursement r = list.get(position);

        holder.tvEmprunt.setText("Emprunt ID: " + r.getEmpruntId());
        holder.tvMontant.setText("Montant: " + r.getMontant());
        holder.tvDate.setText("Date: " + r.getDate());

        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Suppression")
                    .setMessage("Supprimer ce remboursement ?")
                    .setPositiveButton("Oui", (d, w) -> {

                        db.deleteRemboursement(r.getId());
                        list.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, list.size());
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvEmprunt, tvMontant, tvDate;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvEmprunt = itemView.findViewById(R.id.tvEmprunt);
            tvMontant = itemView.findViewById(R.id.tvMontant);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}