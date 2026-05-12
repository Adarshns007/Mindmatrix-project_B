package com.prathamchikitse.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.SliderViewHolder> {

    public interface OnBannerClickListener {
        void onBannerClick(BannerItem item);
    }

    private final List<BannerItem> bannerItems;
    private final OnBannerClickListener listener;

    public SliderAdapter(List<BannerItem> bannerItems, OnBannerClickListener listener) {
        this.bannerItems = bannerItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SliderViewHolder(
                LayoutInflater.from(parent.getContext()).inflate(
                        R.layout.item_slider,
                        parent,
                        false
                )
        );
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
        BannerItem item = bannerItems.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return bannerItems.size();
    }

    static class SliderViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageView;
        private final TextView tvTitle;
        private final TextView tvSubtitle;

        public SliderViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_slider);
            tvTitle = itemView.findViewById(R.id.tv_banner_title);
            tvSubtitle = itemView.findViewById(R.id.tv_banner_subtitle);
        }

        void bind(BannerItem item, OnBannerClickListener listener) {
            // Check if resource exists, else use placeholder
            try {
                imageView.setImageResource(item.getImageResId());
            } catch (Exception e) {
                imageView.setImageResource(R.drawable.ic_heart);
            }
            
            tvTitle.setText(item.getTitle());
            tvSubtitle.setText(item.getSubtitle());
            
            itemView.setOnClickListener(v -> listener.onBannerClick(item));
        }
    }
}
