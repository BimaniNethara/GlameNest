package com.tishani.myapplication2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signup extends AppCompatActivity {

    EditText etUsername, etPhone, etPassword, etEmail;
    Button btnCreateAccount;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup); // Make sure this is your actual layout file

        // Initialize UI elements
        etUsername = findViewById(R.id.username);
        etPhone = findViewById(R.id.phonenumber);
        etPassword = findViewById(R.id.password);
        etEmail = findViewById(R.id.email);
        btnCreateAccount = findViewById(R.id.createAccount);

        // Set click listener
        if (btnCreateAccount != null) {
            btnCreateAccount.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String username = etUsername.getText().toString().trim();
                    String phone = etPhone.getText().toString().trim();
                    String password = etPassword.getText().toString().trim();
                    String email = etEmail.getText().toString().trim();

                    if (username.isEmpty() || phone.isEmpty() || password.isEmpty() || email.isEmpty()) {
                        Toast.makeText(Signup.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Signup.this, "Account Created Successfully!", Toast.LENGTH_LONG).show();

                        // TODO: Save data to database or Firebase here

                        // Navigate to LoginActivity
                        Intent intent = new Intent(Signup.this, LoginActivity.class);
                        startActivity(intent);
                        finish(); // Close current activity
                    }
                }
            });
        } else {
            Toast.makeText(this, "Error: Create Account button not found!", Toast.LENGTH_LONG).show();
        }
    }
}
