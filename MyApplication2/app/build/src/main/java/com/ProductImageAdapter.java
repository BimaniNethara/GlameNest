package com.tishani.myapplication2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ProductImageAdapter extends RecyclerView.Adapter<ProductImageAdapter.ImageViewHolder> {

    private Context context;
    private List<Integer> imageUrls;
    private OnImageClickListener listener;

    // Interface for click callbacks
    public interface OnImageClickListener {
        void onImageClick(int position);
    }

    // Setter for click listener
    public void setOnImageClickListener(OnImageClickListener listener) {
        this.listener = listener;
    }

    // Constructor
    public ProductImageAdapter(Context context, List<Integer> imageUrls) {
        this.context = context;
        this.imageUrls = imageUrls;
    }

    @NonNull
    @Override
    public ImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product_image, parent, false);
        return new ImageViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ImageViewHolder holder, int position) {
        Integer imageUrl = imageUrls.get(position);

        // Load image using Glide
        Glide.with(context)
                .load(imageUrl)
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return imageUrls.size();
    }

    static class ImageViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ImageViewHolder(@NonNull View itemView, OnImageClickListener listener) {
            super(itemView);
            imageView = itemView.findViewById(R.id.productImageView);

            imageView.setOnClickListener(v -> {
                if (listener != null) {
                    int pos = getAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onImageClick(pos);
                    }
                }
            });
        }
    }
}
