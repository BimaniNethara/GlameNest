package com.tishani.myapplication2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class activity_Profile extends AppCompatActivity {

    private static final int EDIT_PROFILE_REQUEST = 100;

    private ImageView backArrow;
    private TextView titleText;
    private ImageView profileIcon;

    private LinearLayout editProfileItem;
    private LinearLayout shoppingAddressItem;
    private LinearLayout wishlistItem;
    private LinearLayout orderHistoryItem;
    private LinearLayout notificationMenuItem;
    private LinearLayout paymentItem;
    private LinearLayout logoutItem;

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        backArrow = findViewById(R.id.backArrow);
        titleText = findViewById(R.id.titleText);
        profileIcon = findViewById(R.id.profileIcon);

        editProfileItem = findViewById(R.id.editProfileItem1);
        shoppingAddressItem = findViewById(R.id.shoppingAddressItem);
        wishlistItem = findViewById(R.id.wishlistItem);
        orderHistoryItem = findViewById(R.id.orderHistoryItem);
        notificationMenuItem = findViewById(R.id.notificationMenuItem);
        paymentItem = findViewById(R.id.paymentItem);
        logoutItem = findViewById(R.id.logoutItem);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.navigation_account);

        titleText.setText("My Profile");

        backArrow.setOnClickListener(v -> onBackPressed());

        // Open Edit Profile for result
        editProfileItem.setOnClickListener(v -> {
            Intent intent = new Intent(activity_Profile.this, activity_editProfile.class);
            startActivityForResult(intent, EDIT_PROFILE_REQUEST);
        });

        shoppingAddressItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "Shopping Address Clicked!", Toast.LENGTH_SHORT).show()
        );

        wishlistItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "WishList Clicked!", Toast.LENGTH_SHORT).show()
        );

        orderHistoryItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "Order History Clicked!", Toast.LENGTH_SHORT).show()
        );

        notificationMenuItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "Notifications Menu Item Clicked!", Toast.LENGTH_SHORT).show()
        );

        paymentItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "Payment Clicked!", Toast.LENGTH_SHORT).show()
        );

        logoutItem.setOnClickListener(v ->
                Toast.makeText(activity_Profile.this, "Logout Clicked!", Toast.LENGTH_SHORT).show()
        );

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {

                return true;

            } else if (itemId == R.id.navigation_explore) {
                Toast.makeText(activity_Profile.this, "Explore Clicked", Toast.LENGTH_SHORT).show();
                return true;

            } else if (itemId == R.id.navigation_my_cart) {
                Toast.makeText(activity_Profile.this, "My Cart Clicked", Toast.LENGTH_SHORT).show();
                return true;

            } else if (itemId == R.id.navigation_notification) {
                Toast.makeText(activity_Profile.this, "Notification Clicked", Toast.LENGTH_SHORT).show();
                return true;

            } else if (itemId == R.id.navigation_account) {
                return true; // already here
            }

            return false;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == EDIT_PROFILE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getParcelableExtra("imageUri");
            if (imageUri != null) {
                profileIcon.setImageURI(imageUri);
            }
        }
    }
}
