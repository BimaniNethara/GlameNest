package com.tishani.myapplication2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

public class JustForYouAdapter extends RecyclerView.Adapter<JustForYouAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> productList;

    public JustForYouAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_just_for_you, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.title.setText(product.getDescription());
        holder.price.setText(product.getPrice());

        // Setup ViewPager2 adapter for product images
        ProductImageAdapter adapter = new ProductImageAdapter(context, product.getImageUrls());
        holder.imageViewPager.setAdapter(adapter);


        // Handle click to open SelectViewActivity with product details
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, SelectiveAreaActivity.class);
            intent.putExtra("product", product); // Product must implement Serializable or Parcelable
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        ViewPager2 imageViewPager;
        TextView title, price;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewPager = itemView.findViewById(R.id.itemImageViewPager);
            title = itemView.findViewById(R.id.itemDescription);
            price = itemView.findViewById(R.id.itemPrice);
        }
    }
}
