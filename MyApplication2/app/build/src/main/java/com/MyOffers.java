package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class MyOffers extends AppCompatActivity {
    Button btnShopNow;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_offers);
        btnShopNow = findViewById(R.id.btnShopNow);

        btnShopNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MyOffers.this, PaymentActivity.class);
                startActivity(intent);
            }
        });
    }
}