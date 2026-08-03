package com.tishani.myapplication2;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class item_just_for_you extends AppCompatActivity {

    private RecyclerView justForYouRecyclerView;
    private JustForYouAdapter justForYouAdapter;
    private List<Product> productList;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_just_for_you);

        justForYouRecyclerView = findViewById(R.id.justForYouRecyclerView);
        justForYouRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        productList = createDummyProducts();

        justForYouAdapter = new JustForYouAdapter(this, productList);
        justForYouRecyclerView.setAdapter(justForYouAdapter);
    }

    private List<Product> createDummyProducts() {
        List<Product> products = new ArrayList<>();

        products.add(new Product("Minimalistic Jewelry", "Rs. 5.00", Arrays.asList(
                R.drawable.jewelry_image_1,
                R.drawable.jewelry_image_2,
                R.drawable.jewelry_image_3)));

        products.add(new Product("Cute & Comfy Style", "Rs. 10.00", Arrays.asList(
                R.drawable.outfit_image_1,
                R.drawable.outfit_image_2)));

        products.add(new Product("Festive Lehenga with vibrant colors", "Rs. 20.10", Arrays.asList(
                R.drawable.lehenga_image_1,
                R.drawable.lehenga_image_2,
                R.drawable.lehenga_image_3)));

        products.add(new Product("Good Blender Your Beauty", "Rs. 3.10", Arrays.asList(
                R.drawable.blender_image_1)));

        products.add(new Product("Stylish Watch", "Rs. 25.00", Arrays.asList(
                R.drawable.watch_image_1,
                R.drawable.watch_image_2)));

        products.add(new Product("Comfortable Shoes", "Rs. 45.00", Arrays.asList(
                R.drawable.shoes_image_1)));

        return products;
    }
}
