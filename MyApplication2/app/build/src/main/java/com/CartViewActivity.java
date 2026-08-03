package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class CartViewActivity extends AppCompatActivity {

    private ImageView cartProductImage, backArrow;
    private TextView cartProductDescription, cartProductPrice, cartProductQuantity, cartTotalPrice;
    private Button btnCheckout, btnProceedToPay, btnIncrease, btnDecrease;

    private Product product;
    private double totalAmount = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cart_view_activity);

        // Initialize views
        backArrow = findViewById(R.id.backArrow);
        cartProductImage = findViewById(R.id.cartProductImage);
        cartProductDescription = findViewById(R.id.cartProductDescription);
        cartProductPrice = findViewById(R.id.cartProductPrice);
        cartProductQuantity = findViewById(R.id.cartProductQuantity);
        cartTotalPrice = findViewById(R.id.cartTotalPrice);

        btnCheckout = findViewById(R.id.btnCheckout);
        btnProceedToPay = findViewById(R.id.btnProceedToPay);
        btnIncrease = findViewById(R.id.btnIncrease);
        btnDecrease = findViewById(R.id.btnDecrease);

        // Back arrow click listener
        backArrow.setOnClickListener(v -> {
            Intent intent = new Intent(CartViewActivity.this, SelectiveAreaActivity.class);
            startActivity(intent);
            finish();
        });

        // Get product from intent
        Intent intent = getIntent();
        product = (Product) intent.getSerializableExtra("product");

        if (product != null) {
            cartProductDescription.setText(product.getDescription());
            cartProductPrice.setText("Price: Rs. " + product.getPrice());
            cartProductQuantity.setText(String.valueOf(product.getQuantity()));

            // Load image
            Glide.with(this)
                    .load(product.getImageUrls().get(0))
                    .into(cartProductImage);

            updateTotalPrice();
        } else {
            Toast.makeText(this, "No product data", Toast.LENGTH_SHORT).show();
            finish();
        }

        // Quantity increase
        btnIncrease.setOnClickListener(v -> {
            int quantity = Integer.parseInt(cartProductQuantity.getText().toString());
            quantity++;
            cartProductQuantity.setText(String.valueOf(quantity));
            updateTotalPrice();
        });

        // Quantity decrease
        btnDecrease.setOnClickListener(v -> {
            int quantity = Integer.parseInt(cartProductQuantity.getText().toString());
            if (quantity > 1) {
                quantity--;
                cartProductQuantity.setText(String.valueOf(quantity));
                updateTotalPrice();
            }
        });

        // Checkout button
        btnCheckout.setOnClickListener(v -> {
            Toast.makeText(this, "Checkout Clicked", Toast.LENGTH_SHORT).show();
            // Add your logic here
        });

        // Proceed to payment
        btnProceedToPay.setOnClickListener(v -> {
            int qty = Integer.parseInt(cartProductQuantity.getText().toString());
            product.setQuantity(qty);

            Intent payIntent = new Intent(this, PaymentActivity.class);
            payIntent.putExtra("product", product);
            startActivity(payIntent);
        });
    }

    private void updateTotalPrice() {
        try {
            int quantity = Integer.parseInt(cartProductQuantity.getText().toString());
            double price = Double.parseDouble(product.getPrice());
            totalAmount = price * quantity;
            cartTotalPrice.setText("Total: Rs. " + String.format("%.2f", totalAmount));
        } catch (Exception e) {
            cartTotalPrice.setText("Total: ");
            totalAmount = 0.0;
        }
    }



}
