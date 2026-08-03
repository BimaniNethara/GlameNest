package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class categoryProductsActivity extends AppCompatActivity {

    private TextView categoryTitle;
    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private ArrayList<Product> productList;
    private LinearLayout backArrowLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_products);

        // Initialize views
        categoryTitle = findViewById(R.id.categoryTitle);
        recyclerView = findViewById(R.id.recyclerViewCategoryProducts);
        backArrowLayout = findViewById(R.id.backArrowLayout);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Handle back arrow click
        backArrowLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to Home (MainActivity)
                Intent intent = new Intent(categoryProductsActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });

        // Get category name from intent
        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        if (categoryName != null) {
            categoryTitle.setText(categoryName);
        }

        // Initialize product list
        productList = new ArrayList<>();

        // Add sample products by category
        switch (categoryName) {
            case "Women":
                productList.add(createProduct("New Dress", "$22", R.drawable.new_dress));
                productList.add(createProduct("Crop Top", "$16", R.drawable.crop_top));
                productList.add(createProduct("Evening Gown", "$35", R.drawable.party_gown));
                break;

            case "Men":
                productList.add(createProduct("Men's Formal Shirt", "$18", R.drawable.casual_men));
                productList.add(createProduct("Casual T-Shirt", "$12", R.drawable.formal_men));
                productList.add(createProduct("Men's Jeans", "$25", R.drawable.jeans_men));
                break;

            case "Kids":
                productList.add(createProduct("Kids T-Shirt", "$9", R.drawable.kids_tshirt));
                productList.add(createProduct("Kids Shorts", "$17", R.drawable.kids_short));
                productList.add(createProduct("Kids Shoes", "$15", R.drawable.kids_shoe));
                break;

            case "Accessories":
                productList.add(createProduct("Leather Belt", "$8", R.drawable.leather_belt));
                productList.add(createProduct("Sunglasses", "$12", R.drawable.sunglass));
                productList.add(createProduct("Handbag", "$22", R.drawable.hair_clips));
                break;

            case "Beauty":
                productList.add(createProduct("Lipstick Set", "$15", R.drawable.lipstick_set));
                productList.add(createProduct("Perfume", "$35", R.drawable.perfume));
                productList.add(createProduct("Facial Cream", "$18", R.drawable.facial_cream));
                break;

            case "Footwear":
                productList.add(createProduct("Sneakers", "$3", R.drawable.sneakers));
                productList.add(createProduct("Formal Shoes", "$42", R.drawable.casual_shoe));
                productList.add(createProduct("Sandals", "$20", R.drawable.normal_slipper));
                break;
        }

        // Set up adapter
        productAdapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(productAdapter);
    }

    // Helper method to create a product
    private Product createProduct(String description, String price, int imageResId) {
        ArrayList<Integer> imageList = new ArrayList<>();
        imageList.add(imageResId);
        return new Product(description, price, imageList);
    }
}
