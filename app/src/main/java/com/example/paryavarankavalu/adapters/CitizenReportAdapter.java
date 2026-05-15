package com.example.paryavarankavalu.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paryavarankavalu.R;
import com.example.paryavarankavalu.models.ReportModel;

import java.util.List;

public class CitizenReportAdapter
        extends RecyclerView.Adapter<CitizenReportAdapter.ReportViewHolder> {

    List<ReportModel> reportList;

    public CitizenReportAdapter(List<ReportModel> reportList) {
        this.reportList = reportList;
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_report,
                                parent,
                                false
                        );

        return new ReportViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ReportViewHolder holder,
            int position
    ) {

        ReportModel report = reportList.get(position);

        holder.tvWasteType.setText(
                "Waste Type: " + report.getWasteType()
        );

        holder.tvLocation.setText(
                report.getLocation()
        );

        holder.tvStatus.setText(
                "Status: " + report.getStatus()
        );

        // STATUS COLORS

        if (report.getStatus().equals("Pending")) {

            holder.tvStatus.setTextColor(
                    Color.parseColor("#E65100")
            );

        }

        else if (report.getStatus().equals("Approved")) {

            holder.tvStatus.setTextColor(
                    Color.parseColor("#1565C0")
            );

        }

        else if (report.getStatus().equals("Resolved")) {

            holder.tvStatus.setTextColor(
                    Color.parseColor("#2E7D32")
            );

        }

        else if (report.getStatus().equals("Rejected")) {

            holder.tvStatus.setTextColor(
                    Color.parseColor("#C62828")
            );

        }

        // HIDE ADMIN BUTTONS

        holder.btnApprove.setVisibility(View.GONE);

        holder.btnResolve.setVisibility(View.GONE);

        holder.btnReject.setVisibility(View.GONE);

    }

    @Override
    public int getItemCount() {
        return reportList.size();
    }

    public static class ReportViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvWasteType,
                tvLocation,
                tvStatus;

        View btnApprove,
                btnResolve,
                btnReject;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);

            tvWasteType =
                    itemView.findViewById(R.id.tvWasteType);

            tvLocation =
                    itemView.findViewById(R.id.tvLocation);

            tvStatus =
                    itemView.findViewById(R.id.tvStatus);

            btnApprove =
                    itemView.findViewById(R.id.btnApprove);

            btnResolve =
                    itemView.findViewById(R.id.btnResolve);

            btnReject =
                    itemView.findViewById(R.id.btnReject);
        }
    }
}