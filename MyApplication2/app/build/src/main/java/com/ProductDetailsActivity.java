package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ProductDetailsActivity extends AppCompatActivity {

    private ImageView productImage;
    private TextView productDescription, productPrice;
    private Button btnAddToCart;

    private Product product;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.product_details);

        productImage = findViewById(R.id.productImage);
        productDescription = findViewById(R.id.productDescription);
        productPrice = findViewById(R.id.productPrice);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        // Receive product from intent
        product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            List<Integer> images = product.getImageUrls();
            if (images != null && !images.isEmpty()) {
                productImage.setImageResource(images.get(0));
            }
            productDescription.setText(product.getDescription());
            productPrice.setText(product.getPrice());
        }

        btnAddToCart.setOnClickListener(v -> {
            // Send product to SelectiveAreaActivity for quantity selection
            Intent intent = new Intent(ProductDetailsActivity.this, SelectiveAreaActivity.class);
            intent.putExtra("product", product);
            startActivity(intent);
        });
    }
}
