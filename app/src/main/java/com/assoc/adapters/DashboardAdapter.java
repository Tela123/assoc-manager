package com.assoc.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.models.DashboardItem;

import java.util.ArrayList;

public class DashboardAdapter
        extends RecyclerView.Adapter<DashboardAdapter.ViewHolder> {

    private ArrayList<DashboardItem> items;
    private OnDashboardClickListener listener;

    public DashboardAdapter(
            ArrayList<DashboardItem> items,
            OnDashboardClickListener listener) {

        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(
                        R.layout.item_dashboard,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        DashboardItem item = items.get(position);

        holder.tvTitre.setText(item.getTitre());
        holder.ivIcon.setImageResource(item.getIcon());

        holder.cardDashboard.setOnClickListener(v ->
                listener.onItemClick(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView ivIcon;
        TextView tvTitre;
        CardView cardDashboard;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ivIcon = itemView.findViewById(R.id.ivIcon);
            tvTitre = itemView.findViewById(R.id.tvTitre);
            cardDashboard = itemView.findViewById(R.id.cardDashboard);
        }
    }

    public interface OnDashboardClickListener {
        void onItemClick(int position);
    }
}