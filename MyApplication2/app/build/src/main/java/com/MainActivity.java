package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView justForYouRecyclerView;
    private BottomNavigationView bottomNavigationView;
    private ViewPager2 superDealsViewPager;
    private ImageButton superDealsLeftArrow;
    private ImageButton superDealsRightArrow;
    private List<Integer> superDealImageResources;

    private ImageView menuIcon;
    private ImageView notificationIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Super Deals ViewPager2 ---
        superDealsViewPager = findViewById(R.id.superDealsViewPager);
        superDealsLeftArrow = findViewById(R.id.superDealsLeftArrow);
        superDealsRightArrow = findViewById(R.id.superDealsRightArrow);

        superDealImageResources = Arrays.asList(
                R.drawable.super_deal_image_1,
                R.drawable.uper_deal_image_2,
                R.drawable.super_deal_image_3,
                R.drawable.super_deal_image_4
        );

        SuperDealsPagerAdapter superDealsPagerAdapter = new SuperDealsPagerAdapter(superDealImageResources);
        superDealsViewPager.setAdapter(superDealsPagerAdapter);

        superDealsLeftArrow.setOnClickListener(v -> {
            int currentItem = superDealsViewPager.getCurrentItem();
            superDealsViewPager.setCurrentItem(currentItem > 0 ? currentItem - 1 : superDealImageResources.size() - 1, true);
        });

        superDealsRightArrow.setOnClickListener(v -> {
            int currentItem = superDealsViewPager.getCurrentItem();
            superDealsViewPager.setCurrentItem(currentItem < superDealImageResources.size() - 1 ? currentItem + 1 : 0, true);
        });

        // --- Just For You RecyclerView ---
        justForYouRecyclerView = findViewById(R.id.justForYouRecyclerView);
        justForYouRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Product> dummyProductList = new ArrayList<>();
        dummyProductList.add(new Product("Minimalistic jewelry", "$5.00", Arrays.asList(R.drawable.jewelry_image_1, R.drawable.jewelry_image_2, R.drawable.jewelry_image_3)));
        dummyProductList.add(new Product("Cute & Comfy Style", "$10.00", Arrays.asList(R.drawable.outfit_image_1, R.drawable.outfit_image_2)));
        dummyProductList.add(new Product("Festive Lehenga with vibrant colors", "$20.10", Arrays.asList(R.drawable.lehenga_image_1, R.drawable.lehenga_image_2, R.drawable.lehenga_image_3)));
        dummyProductList.add(new Product("Good blender your beauty", "$3.10", Arrays.asList(R.drawable.blender_image_1)));
        dummyProductList.add(new Product("Stylish Watch", "$25.00", Arrays.asList(R.drawable.watch_image_1, R.drawable.watch_image_2)));
        dummyProductList.add(new Product("Comfortable Shoes", "$45.00", Arrays.asList(R.drawable.shoes_image_1)));

        JustForYouAdapter justForYouAdapter = new JustForYouAdapter(this, dummyProductList);
        justForYouRecyclerView.setAdapter(justForYouAdapter);

        // --- Bottom Navigation ---
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.navigation_home) {
                    return true;
                } else if (itemId == R.id.navigation_explore) {
                    Toast.makeText(MainActivity.this, "Explore Clicked", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.navigation_my_cart) {
                    Toast.makeText(MainActivity.this, "My Cart Clicked", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this, CartViewActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_notification) {
                    Toast.makeText(MainActivity.this, "Notification Clicked", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.navigation_account) {
                    startActivity(new Intent(MainActivity.this, activity_Profile.class));
                    return true;
                }
                return false;
            }
        });
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);

        // --- Top Bar Icons ---
        menuIcon = findViewById(R.id.menuIcon);
        notificationIcon = findViewById(R.id.notificationIcon);

        menuIcon.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Menu Icon Clicked!", Toast.LENGTH_SHORT).show();
        });

        notificationIcon.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Top Notification Icon Clicked!", Toast.LENGTH_SHORT).show();
        });

        // --- Category Click Logic ---
        LinearLayout categoryWomen = findViewById(R.id.categoryWomen);
        LinearLayout categoryMen = findViewById(R.id.categoryMen);
        LinearLayout categoryKids = findViewById(R.id.categoryKids);
        LinearLayout categoryAccessories = findViewById(R.id.categoryAccessories);
        LinearLayout categoryBeauty = findViewById(R.id.categoryBeauty);
        LinearLayout categoryFootwear = findViewById(R.id.categoryFootwear);

        categoryWomen.setOnClickListener(v -> openCategoryProducts("Women"));
        categoryMen.setOnClickListener(v -> openCategoryProducts("Men"));
        categoryKids.setOnClickListener(v -> openCategoryProducts("Kids"));
        categoryAccessories.setOnClickListener(v -> openCategoryProducts("Accessories"));
        categoryBeauty.setOnClickListener(v -> openCategoryProducts("Beauty"));
        categoryFootwear.setOnClickListener(v -> openCategoryProducts("Footwear"));
    }

    private void openCategoryProducts(String categoryName) {
        Intent intent = new Intent(this, categoryProductsActivity.class);
        intent.putExtra("CATEGORY_NAME", categoryName);
        startActivity(intent);
    }
}
