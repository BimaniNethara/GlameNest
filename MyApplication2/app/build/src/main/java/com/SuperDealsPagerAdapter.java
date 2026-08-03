package com.tishani.myapplication2; // <<< IMPORTANT: This MUST match your app's package exactly

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// This class should be 'public' if it's in its own .java file
public class SuperDealsPagerAdapter extends RecyclerView.Adapter<SuperDealsPagerAdapter.SuperDealViewHolder> {

    private List<Integer> imageUrls;

    public SuperDealsPagerAdapter(List<Integer> imageUrls) {
        this.imageUrls = imageUrls;
    }

    static class SuperDealViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public SuperDealViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.superDealImageView);
        }
    }

    @NonNull
    @Override
    public SuperDealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_super_deal_image, parent, false);
        return new SuperDealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuperDealViewHolder holder, int position) {
        holder.imageView.setImageResource(imageUrls.get(position));
    }

    @Override
    public int getItemCount() {
        return imageUrls.size();
    }
}