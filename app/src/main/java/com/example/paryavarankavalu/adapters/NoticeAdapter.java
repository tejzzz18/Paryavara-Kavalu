package com.example.paryavarankavalu.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paryavarankavalu.R;
import com.example.paryavarankavalu.models.NoticeModel;

import java.util.List;

public class NoticeAdapter
        extends RecyclerView.Adapter<NoticeAdapter.NoticeViewHolder> {

    List<NoticeModel> noticeList;

    public NoticeAdapter(List<NoticeModel> noticeList) {
        this.noticeList = noticeList;
    }

    @NonNull
    @Override
    public NoticeViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_notice,
                                parent,
                                false
                        );

        return new NoticeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull NoticeViewHolder holder,
            int position
    ) {

        NoticeModel notice = noticeList.get(position);

        holder.tvTitle.setText(
                notice.getTitle()
        );

        holder.tvDescription.setText(
                notice.getDescription()
        );

    }

    @Override
    public int getItemCount() {
        return noticeList.size();
    }

    public static class NoticeViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvTitle, tvDescription;

        public NoticeViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle =
                    itemView.findViewById(R.id.tvNoticeTitle);

            tvDescription =
                    itemView.findViewById(R.id.tvNoticeDescription);
        }
    }
}