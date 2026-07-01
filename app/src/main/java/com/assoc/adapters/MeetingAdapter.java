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
import com.assoc.activities.EditMeetingActivity;
import com.assoc.activities.ViewMeetingActivity;
import com.assoc.database.DatabaseHelper;
import com.assoc.models.Meeting;

import java.util.ArrayList;

public class MeetingAdapter extends RecyclerView.Adapter<MeetingAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Meeting> meetings;
    private DatabaseHelper db;

    public MeetingAdapter(Context context, ArrayList<Meeting> meetings) {
        this.context = context;
        this.meetings = meetings;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_meeting, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Meeting meeting = meetings.get(position);

        holder.tvTitle.setText(meeting.getTitre());
        holder.tvDate.setText(meeting.getDate());
        holder.tvLocation.setText(meeting.getLieu());

        // Voir
        holder.btnView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            context,
                            ViewMeetingActivity.class
                    );

            intent.putExtra(
                    "meeting_id",
                    meeting.getId()
            );

            context.startActivity(intent);
        });

        // Modifier
        holder.btnEdit.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            context,
                            EditMeetingActivity.class
                    );

            intent.putExtra(
                    "meeting_id",
                    meeting.getId()
            );

            context.startActivity(intent);
        });

        // Supprimer
        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Suppression")
                    .setMessage("Supprimer cette réunion ?")
                    .setPositiveButton("Oui", (dialog, which) -> {

                        db.deleteMeeting(
                                meeting.getId()
                        );

                        meetings.remove(position);

                        notifyItemRemoved(position);

                        notifyItemRangeChanged(
                                position,
                                meetings.size()
                        );
                    })
                    .setNegativeButton(
                            "Non",
                            null
                    )
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return meetings.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvDate;
        TextView tvLocation;

        ImageButton btnView;
        ImageButton btnEdit;
        ImageButton btnDelete;

        public ViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvTitle =
                    itemView.findViewById(
                            R.id.tvTitle
                    );

            tvDate =
                    itemView.findViewById(
                            R.id.tvDate
                    );

            tvLocation =
                    itemView.findViewById(
                            R.id.tvLocation
                    );

            btnView =
                    itemView.findViewById(
                            R.id.btnView
                    );

            btnEdit =
                    itemView.findViewById(
                            R.id.btnEdit
                    );

            btnDelete =
                    itemView.findViewById(
                            R.id.btnDelete
                    );
        }
    }
}