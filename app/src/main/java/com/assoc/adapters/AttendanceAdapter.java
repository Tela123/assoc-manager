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
import com.assoc.activities.EditAttendanceActivity;
import com.assoc.activities.ViewAttendanceActivity;
import com.assoc.models.Attendance;

import java.util.ArrayList;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Attendance> attendanceList;

    public AttendanceAdapter(Context context, ArrayList<Attendance> attendanceList) {
        this.context = context;
        this.attendanceList = attendanceList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvMemberId, tvMeetingId, tvStatus;
        ImageButton btnView, btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvMemberId = itemView.findViewById(R.id.tvMemberId);
            tvMeetingId = itemView.findViewById(R.id.tvMeetingId);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            btnView = itemView.findViewById(R.id.btnView);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_attendance, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Attendance attendance = attendanceList.get(position);

        holder.tvMemberId.setText("Membre : " + attendance.getMemberId());
        holder.tvMeetingId.setText("Réunion : " + attendance.getMeetingId());
        holder.tvStatus.setText(attendance.getStatut());

        holder.btnView.setOnClickListener(v -> {

            Intent intent = new Intent(context, ViewAttendanceActivity.class);

            intent.putExtra("id", attendance.getId());
            intent.putExtra("memberId", attendance.getMemberId());
            intent.putExtra("meetingId", attendance.getMeetingId());
            intent.putExtra("status", attendance.getStatut());

            context.startActivity(intent);
        });

        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(context, EditAttendanceActivity.class);

            intent.putExtra("id", attendance.getId());
            intent.putExtra("memberId", attendance.getMemberId());
            intent.putExtra("meetingId", attendance.getMeetingId());
            intent.putExtra("status", attendance.getStatut());

            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Suppression")
                    .setMessage("Supprimer cette présence ?")
                    .setPositiveButton("Oui", (dialog, which) -> {

                    })
                    .setNegativeButton("Non", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return attendanceList.size();
    }
}