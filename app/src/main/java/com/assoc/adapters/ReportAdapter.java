package com.assoc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assoc.R;
import com.assoc.models.Report;

import java.util.ArrayList;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Report> list;

    public ReportAdapter(Context context, ArrayList<Report> list) {
        this.context = context;
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvResume, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvResume = itemView.findViewById(R.id.tvResume);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_report, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Report r = list.get(position);

        holder.tvResume.setText(r.getResume());
        holder.tvDate.setText(r.getDateCreation());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}