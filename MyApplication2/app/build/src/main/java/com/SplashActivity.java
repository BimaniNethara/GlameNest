package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen); // Your splash_screen.xml layout

        Button getStartedButton = findViewById(R.id.getStartedButton);

        getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Onboard.java instead of MainActivity
                Intent intent = new Intent(SplashActivity.this, OnboardActivity.class);
                startActivity(intent);
                finish(); // Prevent going back to SplashActivity
            }
        });
    }
}
