package com.assoc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.models.Document;

import java.util.ArrayList;

public class DocumentAdapter extends RecyclerView.Adapter<DocumentAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Document> list;

    public DocumentAdapter(Context context, ArrayList<Document> list) {
        this.context = context;
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitre, tvType, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitre = itemView.findViewById(R.id.tvTitre);
            tvType = itemView.findViewById(R.id.tvType);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_document, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Document d = list.get(position);

        holder.tvTitre.setText(d.getTitre());
        holder.tvType.setText(d.getType());
        holder.tvDate.setText(d.getDateCreation());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}