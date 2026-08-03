package com.tishani.myapplication2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class activity_editProfile extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private EditText firstName, lastName, userName, email, phone;
    private Button saveChangesButton;
    private ImageView backArrow, profileIcon;

    private Uri selectedImageUri = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editprofile);

        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        userName = findViewById(R.id.userName);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);

        saveChangesButton = findViewById(R.id.saveChangesButton);
        backArrow = findViewById(R.id.backArrow);
        profileIcon = findViewById(R.id.profileIcon);

        // Pick image from gallery
        profileIcon.setOnClickListener(v -> openImagePicker());

        backArrow.setOnClickListener(v -> finish());

        saveChangesButton.setOnClickListener(v -> {
            String fname = firstName.getText().toString().trim();
            String lname = lastName.getText().toString().trim();
            String uname = userName.getText().toString().trim();
            String userEmail = email.getText().toString().trim();
            String userPhone = phone.getText().toString().trim();

            if (fname.isEmpty() || lname.isEmpty() || uname.isEmpty() || userEmail.isEmpty()) {
                Toast.makeText(activity_editProfile.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            getSharedPreferences("UserProfile", MODE_PRIVATE)
                    .edit()
                    .putString("firstName", fname)
                    .putString("lastName", lname)
                    .putString("userName", uname)
                    .putString("email", userEmail)
                    .putString("phone", userPhone)
                    .apply();

            Toast.makeText(activity_editProfile.this, "Changes Saved!", Toast.LENGTH_SHORT).show();

            Intent resultIntent = new Intent();
            if (selectedImageUri != null) {
                resultIntent.putExtra("imageUri", selectedImageUri);
            }
            setResult(RESULT_OK, resultIntent);
            finish();
        });

        // ✅ Bottom Navigation Logic
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.navigation_account); // Highlight current tab

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                Intent intent = new Intent(activity_editProfile.this, MainActivity.class);
                startActivity(intent);
                finish(); // Optional
                return true;
            }
            return false;
        });
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            profileIcon.setImageURI(selectedImageUri);
        }
    }
}
