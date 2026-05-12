package com.prathamchikitse.app;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class EmergencyAdapter extends RecyclerView.Adapter<EmergencyAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(EmergencyItem item);
    }

    private List<EmergencyItem> items;
    private final OnItemClickListener listener;

    public EmergencyAdapter(List<EmergencyItem> items, OnItemClickListener listener) {
        this.items = new ArrayList<>(items);
        this.listener = listener;
    }

    public void updateList(List<EmergencyItem> newItems) {
        this.items = new ArrayList<>(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emergency_tile, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EmergencyItem item = items.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvTitleKannada.setText(item.getTitleKannada());
        holder.ivIcon.setImageResource(item.getIconResId());
        
        try {
            int color = Color.parseColor(item.getColorHex());
            holder.cardView.setCardBackgroundColor(color);
            
            // Adding a slight overlay to the icon background for a "softer" look
            View iconBg = holder.itemView.findViewById(R.id.icon_bg);
            if (iconBg != null) {
                iconBg.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.WHITE));
                iconBg.setAlpha(0.2f);
            }
        } catch (Exception e) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E74C3C"));
        }
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivIcon;
        TextView tvTitle, tvTitleKannada;

        ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.card_emergency);
            ivIcon = view.findViewById(R.id.iv_emergency_icon);
            tvTitle = view.findViewById(R.id.tv_emergency_title);
            tvTitleKannada = view.findViewById(R.id.tv_emergency_kannada);
        }
    }
}
