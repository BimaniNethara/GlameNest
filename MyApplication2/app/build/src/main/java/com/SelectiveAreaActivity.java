package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SelectiveAreaActivity extends AppCompatActivity {

    private ImageView selectedProductImage, backArrow;
    private TextView selectedProductDescription, selectedProductPrice, tvQuantity;
    private ImageButton btnDecrease, btnIncrease, btnRemove;
    private Button btnGoToCart;

    private Product product;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.selective_area);

        selectedProductImage = findViewById(R.id.selectedProductImage);
        selectedProductDescription = findViewById(R.id.selectedProductDescription);
        selectedProductPrice = findViewById(R.id.selectedProductPrice);
        tvQuantity = findViewById(R.id.tvQuantity);

        btnDecrease = findViewById(R.id.btnDecrease);
        btnIncrease = findViewById(R.id.btnIncrease);
        btnRemove = findViewById(R.id.btnRemove);
        btnGoToCart = findViewById(R.id.btnGoToCart);
        backArrow = findViewById(R.id.backArrow); // Back icon

        product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            selectedProductDescription.setText(product.getDescription());
            selectedProductPrice.setText(product.getPrice());
            tvQuantity.setText(String.valueOf(product.getQuantity()));

            if (product.getImageUrls() != null && !product.getImageUrls().isEmpty()) {
                selectedProductImage.setImageResource(product.getImageUrls().get(0));
            }
        }

        btnIncrease.setOnClickListener(v -> {
            int quantity = product.getQuantity() + 1;
            product.setQuantity(quantity);
            tvQuantity.setText(String.valueOf(quantity));
        });

        btnDecrease.setOnClickListener(v -> {
            int quantity = product.getQuantity();
            if (quantity > 1) {
                quantity--;
                product.setQuantity(quantity);
                tvQuantity.setText(String.valueOf(quantity));
            } else {
                Toast.makeText(this, "Quantity can't be less than 1", Toast.LENGTH_SHORT).show();
            }
        });

        btnRemove.setOnClickListener(v -> {
            product.setQuantity(0);
            tvQuantity.setText("0");
            Toast.makeText(this, "Product removed", Toast.LENGTH_SHORT).show();

            btnIncrease.setEnabled(false);
            btnDecrease.setEnabled(false);
            btnRemove.setEnabled(false);
        });

        btnGoToCart.setOnClickListener(v -> {
            if (product.getQuantity() > 0) {
                Intent intent = new Intent(SelectiveAreaActivity.this, CartViewActivity.class);
                intent.putExtra("product", product);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Add product before going to cart", Toast.LENGTH_SHORT).show();
            }
        });

        // Go back when back arrow is clicked
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed(); // default behavior or customize if needed
    }
}
