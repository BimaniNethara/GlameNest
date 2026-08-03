package com.tishani.myapplication2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private ArrayList<Product> productList;

    public ProductAdapter(Context context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView productName, productPrice;
        ImageView productImage;

        public ProductViewHolder(View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.productName2);
            productPrice = itemView.findViewById(R.id.productPrice1);
            productImage = itemView.findViewById(R.id.productImage1);
        }
    }

    @Override
    public ProductViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product_card, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductViewHolder holder, int position) {
        Product currentProduct = productList.get(position);

        // ✅ Set product description instead of getName()
        holder.productName.setText(currentProduct.getDescription());

        // ✅ Set first image from imageUrls list
        if (currentProduct.getImageUrls() != null && !currentProduct.getImageUrls().isEmpty()) {
            holder.productImage.setImageResource(currentProduct.getImageUrls().get(0));
        }


        // ✅ Set product price
        holder.productPrice.setText(currentProduct.getPrice());
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
